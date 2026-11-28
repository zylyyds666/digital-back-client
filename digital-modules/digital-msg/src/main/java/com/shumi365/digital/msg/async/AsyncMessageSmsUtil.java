package com.shumi365.digital.msg.async;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.text.StrBuilder;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.StrUtil;
import lombok.extern.slf4j.Slf4j;
import com.shumi365.digital.core.common.enums.MessageTemplateSmsEnum;
import com.shumi365.digital.core.common.enums.MessageTemplateTypeEnum;
import com.shumi365.digital.core.common.enums.UserTypeEnum;
import com.shumi365.digital.msg.domain.dto.TemplateMessageSendDTO;
import com.shumi365.digital.msg.manage.SmsManageFactory;
import com.shumi365.digital.system.domain.vo.SysUserVo;
import com.shumi365.digital.system.service.ISysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

/**
 * 异步短信消息发送工具类
 * @author qun
 */
@Slf4j
@Component
public class AsyncMessageSmsUtil {

    @Autowired
    private SmsManageFactory smsManageFactory;

    @Autowired
    private ISysUserService sysUserService;

    /**
     * 发送短信消息
     */
    @Async
    public void sendMessage(TemplateMessageSendDTO sendDTO) {
        if (null == sendDTO) {
            return ;
        }
        String messageTemplate = sendDTO.getMessageTemplate();
        if (StrUtil.isBlank(messageTemplate)) {
            log.warn("发送模板消息失败，模板为空");
            return ;
        }
        MessageTemplateTypeEnum messageTemplateTypeEnum = MessageTemplateTypeEnum.valueOf(messageTemplate);
        if (null == messageTemplateTypeEnum) {
            log.warn("发送短信模板消息失败，消息模板类型不存在：{}", messageTemplate);
            return ;
        }

        // 发送短信
        if (messageTemplateTypeEnum.isSendSms()) {
            MessageTemplateSmsEnum messageTemplateSmsEnum = MessageTemplateSmsEnum.valueOf(messageTemplate);
            if (null == messageTemplateSmsEnum) {
                log.warn("发送模板消息失败，短信消息模板不存在：{}", messageTemplate);
            } else {
                List<String> mobileList = getMobileList(sendDTO);
                if (CollUtil.isEmpty(mobileList)) {
                    log.warn("发送短信模板消息失败，发送目的手机号不存在");
                }

                String businessType = messageTemplateTypeEnum.getDescription();
                String content = AsyncMessageUtil.createMessageContent(messageTemplateSmsEnum.getDescription(), sendDTO.getParamsMap());

                try {
                    StrBuilder sb = new StrBuilder();
                    int count = 0;
                    for (String mobile : mobileList) {
                        count++;
                        sb.append(",").append(mobile);

                        if (count >= 1000) {
                            try {
                                smsManageFactory.getSmsManage().sendSms(businessType, sb.subString(1), content);
                            } catch (Exception e) {
                                log.warn("异步短信发送失败", e.getLocalizedMessage());
                            }
                            count = 0;
                            sb = new StrBuilder();
                        }
                    }
                    if (count >= 0) {
                        try {
                            smsManageFactory.getSmsManage().sendSms(businessType, sb.subString(1), content);
                        } catch (Exception e) {
                            log.warn("异步短信发送失败", e.getLocalizedMessage());
                        }
                    }
                } catch (Exception e) {
                    log.warn("异步短信发送失败", e.getLocalizedMessage());
                }
            }
        }
    }

    /**
     * 获取手机号列表
     * @param sendDTO
     * @return
     */
    public List<String> getMobileList(TemplateMessageSendDTO sendDTO) {
        List<String> mobileList = new ArrayList<>();
        if (null == sendDTO) {
            return mobileList;
        }

        if (ArrayUtil.isNotEmpty(sendDTO.getSendToUserIds())) {
            for (Long userId : sendDTO.getSendToUserIds()) {
                SysUserVo sysUserVo = sysUserService.selectByUserId(userId);
                if (null != sysUserVo && StrUtil.isNotBlank(sysUserVo.getMobile())) {
                    mobileList.add(sysUserVo.getMobile());
                }
            }
        }

        if (ArrayUtil.isNotEmpty(sendDTO.getSendToUnitIds())) {
            for (Long unitId : sendDTO.getSendToUnitIds()) {
                SysUserVo sysUserVo = sysUserService.findByInstitutionId(UserTypeEnum.UNIT.getValue(), unitId);
                if (null != sysUserVo && StrUtil.isNotBlank(sysUserVo.getMobile())) {
                    mobileList.add(sysUserVo.getMobile());
                }
            }
        }

        if (ArrayUtil.isNotEmpty(sendDTO.getSendToUniversityIds())) {
            for (Long universityId : sendDTO.getSendToUniversityIds()) {
                SysUserVo sysUserVo = sysUserService.findByInstitutionId(UserTypeEnum.AGENT.getValue(),  universityId);
                if (null != sysUserVo && StrUtil.isNotBlank(sysUserVo.getMobile())) {
                    mobileList.add(sysUserVo.getMobile());
                }
            }
        }

        return mobileList;
    }
}