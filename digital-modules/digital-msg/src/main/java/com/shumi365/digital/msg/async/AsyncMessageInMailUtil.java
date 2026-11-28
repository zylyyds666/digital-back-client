package com.shumi365.digital.msg.async;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.enums.MessageRangeTypeEnum;
import com.shumi365.digital.core.common.enums.MessageTemplateInMailEnum;
import com.shumi365.digital.core.common.enums.MessageTemplateTypeEnum;
import com.shumi365.digital.core.common.enums.UserTypeEnum;
import com.shumi365.digital.msg.domain.dto.TemplateMessageSendDTO;
import com.shumi365.digital.system.domain.dto.SysMessageAddDTO;
import com.shumi365.digital.system.domain.vo.SysUserVo;
import com.shumi365.digital.system.service.ISysMessageService;
import com.shumi365.digital.system.service.ISysUserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * 异步站内信消息发送工具类
 * @author qun
 */
@Slf4j
@Component
public class AsyncMessageInMailUtil {

    @Autowired(required = false)
    private ISysMessageService sysMessageService;

    @Autowired
    private ISysUserService sysUserService;

    /**
     * 发送站内信消息
     */
    @Async
    public void sendMessage(TemplateMessageSendDTO sendDTO) {
        if (null == sendDTO) {
            return ;
        }

        try {
            String messageTemplate = sendDTO.getMessageTemplate();
            if (StrUtil.isBlank(messageTemplate)) {
                log.warn("发送站内信模板消息失败，模板为空");
                return ;
            }
            MessageTemplateTypeEnum messageTemplateTypeEnum = MessageTemplateTypeEnum.valueOf(messageTemplate);
            if (null == messageTemplateTypeEnum) {
                log.warn("发送站内信模板消息失败，消息模板类型不存在：{}", messageTemplate);
                return ;
            }

            if(messageTemplateTypeEnum.isSendInMail()) {
                SysMessageAddDTO addDTO = new SysMessageAddDTO();
                addDTO.setType(messageTemplateTypeEnum.getMessageType());
                addDTO.setRangeType(MessageRangeTypeEnum.APPOINT.getValue());
                addDTO.setTitle(messageTemplateTypeEnum.getDescription());
                MessageTemplateInMailEnum messageTemplateInMailEnum = MessageTemplateInMailEnum.valueOf(messageTemplate);
                if (null == messageTemplateInMailEnum) {
                    log.warn("发送模板消息失败，站内信消息模板不存在：{}", messageTemplate);
                } else {
                    List<Long> userIdList = getUserIdList(sendDTO);
                    if (CollUtil.isEmpty(userIdList)) {
                        log.warn("发送站内信模板消息失败，发送目的用户不存在");
                        return ;
                    }

                    addDTO.setContent(AsyncMessageUtil.createMessageContent(messageTemplateInMailEnum.getDescription(), sendDTO.getParamsMap()));
                    addDTO.setUserIds(ArrayUtil.toArray(userIdList, Long.class));

                    sysMessageService.addMessage(addDTO);
                }
            }
        } catch (Exception e) {
            log.warn("异步站内信发送失败", e.getLocalizedMessage());
        }
    }

    /**
     * 获取用户列表
     * @param sendDTO
     * @return
     */
    public List<Long> getUserIdList(TemplateMessageSendDTO sendDTO) {
        List<Long> userIdList = new ArrayList<>();
        if (null == sendDTO) {
            return userIdList;
        }

        if (ArrayUtil.isNotEmpty(sendDTO.getSendToUserIds())) {
            for (Long userId : sendDTO.getSendToUserIds()) {
                SysUserVo sysUserVo = sysUserService.selectByUserId(userId);
                if (null != sysUserVo) {
                    userIdList.add(sysUserVo.getId());
                }
            }
        }

        if (ArrayUtil.isNotEmpty(sendDTO.getSendToUnitIds())) {
            for (Long unitId : sendDTO.getSendToUnitIds()) {
                SysUserVo sysUserVo = sysUserService.findByInstitutionId(UserTypeEnum.UNIT.getValue(), unitId);
                if (null != sysUserVo) {
                    userIdList.add(sysUserVo.getId());
                }
            }
        }

        if (ArrayUtil.isNotEmpty(sendDTO.getSendToUniversityIds())) {
            for (Long universityId : sendDTO.getSendToUniversityIds()) {
                SysUserVo sysUserVo = sysUserService.findByInstitutionId(UserTypeEnum.AGENT.getValue(), universityId);
                if (null != sysUserVo) {
                    userIdList.add(sysUserVo.getId());
                }
            }
        }

        return userIdList;
    }
}