package com.shumi365.digital.msg.manage.impl;

import cn.hutool.core.util.RandomUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.crypto.digest.DigestUtil;
import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import lombok.extern.slf4j.Slf4j;
import com.shumi365.digital.core.common.domain.vo.SmsShumiSetting;
import com.shumi365.digital.core.common.enums.ConfigCategoryEnum;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.msg.domain.entity.SmsLog;
import com.shumi365.digital.msg.manage.SmsManage;
import com.shumi365.digital.msg.service.ISmsLogService;
import com.shumi365.digital.system.service.ISysConfigService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * @author exrick
 */
@Slf4j
@Component
public class ShumiSmsManage implements SmsManage {

    private static final String SMS_SHUMI_SEND_RUI = "/sms/v1/message/send";

    @Autowired
    private ISysConfigService sysConfigService;

    @Autowired
    private ISmsLogService smsLogService;

    @Override
    public SmsShumiSetting getSmsShumiSetting() {

        SmsShumiSetting smsShumiSetting = sysConfigService.selectSmsShumiSetting();

        if (null == smsShumiSetting) {
            throw new MyException("暂不支持数米短信配置，请检查配置");
        }

        return smsShumiSetting;
    }

    @Override
    public void sendSms(String businessType, String mobile, String content) {
        if (StrUtil.isBlank(mobile)) {
            throw new MyException("手机号不能为空");
        }
        if (null == content) {
            throw new MyException("内容不能为空");
        }

        SmsShumiSetting smsShumiSetting = getSmsShumiSetting();

        HashMap<String, Object> requestMap = new HashMap<>();

        long timestamp =  System.currentTimeMillis();
        int nonce = RandomUtil.randomInt(10000, 99999);

        requestMap.put("account", smsShumiSetting.getAccount());
        requestMap.put("timestamp", timestamp);
        requestMap.put("nonce", nonce);
        requestMap.put("signType", "md5");

        StringBuilder sbKey = new StringBuilder();
        sbKey.append(smsShumiSetting.getAccount()).append(timestamp).append(smsShumiSetting.getSecretKey()).append(nonce);
        requestMap.put("signature", DigestUtil.md5Hex(sbKey.toString()).toUpperCase());
        requestMap.put("paramsType", "normal");

        HashMap<String, Object> paramMap = new HashMap<>();
        paramMap.put("mobile", mobile);

        String contentFull = createSmsContent(smsShumiSetting.getSignName(), content);
        paramMap.put("content", contentFull);
        requestMap.put("params", JSONUtil.toJsonStr(paramMap));

        String requestData = JSONUtil.toJsonStr(requestMap);
        String result = HttpUtil.createPost(smsShumiSetting.getUrl() + SMS_SHUMI_SEND_RUI)
                .contentType("application/json")
                .body(requestData).execute().body();
        log.info("smsSend request[{}] result[{}]", JSONUtil.toJsonStr(requestMap), result);

        try {
            // 添加短信日志
            int submitStatus = 1;
            String submitKey = "";
            String submitMessage = "发送失败";
            JSONObject jSONObject = JSONUtil.parseObj(result);
            if (null != jSONObject) {
                Integer respCode = jSONObject.getInt("respCode");
                if (respCode == 0) {
                    JSONObject jSONData = jSONObject.getJSONObject("data");
                    submitKey = jSONData.getStr("msgid");
                    submitStatus = 0;
                    submitMessage = "发送成功";
                } else {
                    submitMessage = jSONObject.getStr("respDesc");
                }
            } else {
                submitMessage = "发送异常";
            }

            List<SmsLog> smsLogList = new ArrayList<>();
            SmsLog smsLog;
            List<String> list = StrUtil.split(mobile, ",");
            for (String temp : list) {
                smsLog = new SmsLog();

                smsLog.setSmsPlatformType(ConfigCategoryEnum.SMS_SHUMI.getValue());
                smsLog.setSmsKey(smsShumiSetting.getAccount());
                smsLog.setBusinessType(businessType);
                smsLog.setMobile(temp);
                smsLog.setSignName(smsShumiSetting.getSignName());
                smsLog.setContent(contentFull);
                smsLog.setRequestParam(requestData);
                smsLog.setResponseParam(result);
                smsLog.setSubmitStatus(submitStatus);
                smsLog.setSubmitKey(submitKey);
                smsLog.setSubmitMessage(submitMessage);

                smsLogList.add(smsLog);
            }
            // 保存短信日志
            smsLogService.saveBatch(smsLogList);
        } catch (Exception e) {
            log.error("保存发送短信异常", e);
        }
    }

    /**
     * 获取完整短信内容
     * @param sign
     * @param content
     * @return
     */
    private String createSmsContent(String sign, String content) {
        if (StrUtil.isBlank(sign)) {
            sign = "";
        }
        if (StrUtil.isBlank(content)) {
            return "";
        }

        return SMS_SIGN_PREFIX + sign + SMS_SIGN_STUFFIX + content;
    }
}
