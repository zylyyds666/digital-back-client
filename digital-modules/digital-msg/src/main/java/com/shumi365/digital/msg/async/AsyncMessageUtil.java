package com.shumi365.digital.msg.async;

import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.StrUtil;
import lombok.extern.slf4j.Slf4j;
import com.shumi365.digital.core.common.enums.MessageTemplateTypeEnum;
import com.shumi365.digital.core.common.redis.RedisTemplateHelper;
import com.shumi365.digital.msg.domain.dto.TemplateMessageSendDTO;
import com.shumi365.digital.system.service.ISysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.Map;

/**
 * 异步消息发送工具类
 * @author qun
 */
@Slf4j
@Component
public class AsyncMessageUtil {

    @Autowired
    private RedisTemplateHelper redisTemplate;

    @Autowired
    private ISysUserService sysUserService;

    @Autowired
    private AsyncMessageInMailUtil asyncMessageInMailUtil;

    @Autowired
    private AsyncMessageSmsUtil asyncMessageSmsUtil;

    /**
     * 发送模板消息
     */
    @Async
    public void sendTemplateMessage(TemplateMessageSendDTO sendDTO) {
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
            log.warn("发送模板消息失败，消息模板类型不存在：{}", messageTemplate);
            return ;
        }

        if (ArrayUtil.isEmpty(sendDTO.getSendToUserIds())
                && ArrayUtil.isEmpty(sendDTO.getSendToUnitIds())
                && ArrayUtil.isEmpty(sendDTO.getSendToUniversityIds())) {
            log.warn("发送模板消息失败，发送目的用户不存在");
            return ;
        }

        // 发送站内信
        if(messageTemplateTypeEnum.isSendInMail()) {
            asyncMessageInMailUtil.sendMessage(sendDTO);
        }

        // 发送短信
        if (messageTemplateTypeEnum.isSendSms()) {
            asyncMessageSmsUtil.sendMessage(sendDTO);
        }
    }

    /**
     * 创建消息内容
     * @param template 模板
     * @param paramsMap 参数
     * @return
     */
    public static String createMessageContent(String template, Map<String, String> paramsMap) {
        String messageContent = "";

        if (null == template) {
            return messageContent;
        }

        if (null == paramsMap) {
            paramsMap = new HashMap<>();
        }

        return StrUtil.format(template, paramsMap);
    }
}