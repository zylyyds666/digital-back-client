package com.shumi365.digital.msg.manage;

import com.shumi365.digital.core.common.domain.vo.SmsShumiSetting;

/**
 * @author qun
 */
public interface SmsManage {

    // 短信签名前缀
    String SMS_SIGN_PREFIX = "【";

    // 短信签名后缀
    String SMS_SIGN_STUFFIX = "】";

    // 变量符号
    String SMS_REGEX = "\\$\\{}";

    /**
     * 获取配置
     * @return
     */
    SmsShumiSetting getSmsShumiSetting();

    /**
     * 发送短信
     * @param businessType 业务类型
     * @param mobile 手机号
     * @param content 内容
     */
    void sendSms(String businessType, String mobile, String content);
}
