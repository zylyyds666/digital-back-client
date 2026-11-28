package com.shumi365.digital.auth.wxMiniApp.service.impl;

import cn.hutool.core.codec.Base64;
import cn.hutool.core.util.StrUtil;
import cn.hutool.core.util.URLUtil;
import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import com.google.gson.JsonObject;
import lombok.extern.slf4j.Slf4j;
import com.shumi365.digital.auth.domain.dto.GetUnlimitedQRCodeDTO;
import com.shumi365.digital.auth.wxMiniApp.domain.vo.WxMaAccessTokenVo;
import com.shumi365.digital.auth.wxMiniApp.domain.vo.WxMaBaseErrorVo;
import com.shumi365.digital.auth.wxMiniApp.domain.vo.WxMaPhoneNumberInfo;
import com.shumi365.digital.auth.wxMiniApp.service.IWxMiniAppService;
import com.shumi365.digital.core.common.domain.vo.WxMiniAppSetting;
import com.shumi365.digital.core.common.enums.WxMiniAppTypeEnum;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.redis.RedisTemplateHelper;
import com.shumi365.digital.core.common.utils.JacksonUtil;
import com.shumi365.digital.core.config.properties.WxMiniAppProperties;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

/**
 * 微信管理接口实现
 * @author qun
 */
@Slf4j
@Service
public class WxMiniAppServiceImpl implements IWxMiniAppService {

    //缓存key-接口调用凭据
    final String CACHE_ACCESS_TOKEN_URL_KEY = "wxMiniApp:accessToken:%s";

    @Autowired(required = false)
    private WxMiniAppProperties wxMiniAppProperties;

    @Autowired
    private RedisTemplateHelper redisTemplate;

    @Override
    public String getAccessToken(String wxMiniAppType) {
        // 校验
        WxMiniAppTypeEnum.validate(wxMiniAppType);

        // 首先从缓存中获取，如果没有的话，则刷新
        String accessToken = redisTemplate.get(String.format(CACHE_ACCESS_TOKEN_URL_KEY, wxMiniAppType));
        if (StrUtil.isBlank(accessToken)) {
            accessToken = refreshAccessToken(wxMiniAppType);
        }

        return accessToken;
    }

    @Override
    public String refreshAccessToken(String wxMiniAppType) {
        // 校验
        WxMiniAppTypeEnum.validate(wxMiniAppType);

        WxMiniAppSetting wxMiniAppSetting = wxMiniAppProperties.getWxMiniAppSettingByType(wxMiniAppType);

        String url = String.format(GET_ACCESS_TOKEN_URL, wxMiniAppSetting.getAppid(), wxMiniAppSetting.getSecret());

        String response = HttpUtil.get(url, 5000);
        if (StrUtil.isBlank(response)) {
            throw new MyException("获取AccessToken失败");
        }

        // 包含说明获取成功
        if (response.contains("access_token")) {
            WxMaAccessTokenVo wxMaAccessTokenVo = JacksonUtil.from(response, WxMaAccessTokenVo.class);
            if (null != wxMaAccessTokenVo) {
                redisTemplate.set(String.format(CACHE_ACCESS_TOKEN_URL_KEY, wxMiniAppType), wxMaAccessTokenVo.getAccess_token(), (wxMaAccessTokenVo.getExpires_in()-300), TimeUnit.SECONDS);

                return wxMaAccessTokenVo.getAccess_token();
            }
        } else {
            redisTemplate.delete(String.format(CACHE_ACCESS_TOKEN_URL_KEY, wxMiniAppType));
            WxMaBaseErrorVo wxMaBaseErrorVo = JacksonUtil.from(response, WxMaBaseErrorVo.class);
            if (null != wxMaBaseErrorVo) {
                throw new MyException(wxMaBaseErrorVo.getErrmsg());
            }
        }

        throw new MyException("刷新AccessToken失败");
    }

    @Override
    public WxMaPhoneNumberInfo getPhoneNumber(String wxMiniAppType, String code) {
        // 校验
        WxMiniAppTypeEnum.validate(wxMiniAppType);

        String accessToken = getAccessToken(wxMiniAppType);

        String url = GET_PHONE_NUMBER_URL.replaceAll("ACCESS_TOKEN", accessToken);

        JsonObject param = new JsonObject();
        param.addProperty("code", code);
        String response = HttpUtil.post(url, param.toString());

        JSONObject jsonObject = JSONUtil.parseObj(response);
        JSONObject jsonPhone = jsonObject.getJSONObject("phone_info");
        // 包含说明获取成功
        if (null != jsonPhone) {
            return JSONUtil.toBean(jsonPhone, WxMaPhoneNumberInfo.class);
        } else {
            WxMaBaseErrorVo wxMaBaseErrorVo = JacksonUtil.from(response, WxMaBaseErrorVo.class);
            if (null != wxMaBaseErrorVo) {
                checkAccessToken(wxMiniAppType, wxMaBaseErrorVo.getErrcode());

                throw new MyException(JSONUtil.toJsonStr(wxMaBaseErrorVo));
            }
        }

        throw new MyException("手机号验证失败");
    }

    @Override
    public String getUnlimitedQRCode(GetUnlimitedQRCodeDTO getUnlimitedQRCodeDTO) {
        // 校验
        getUnlimitedQRCodeDTO.validate();

        String wxMiniAppType = getUnlimitedQRCodeDTO.getWxMiniAppType();
        String accessToken = getAccessToken(wxMiniAppType);

        String url = GET_UNLIMITED_QRCODE.replaceAll("ACCESS_TOKEN", accessToken);

        JsonObject param = new JsonObject();
        param.addProperty("page", getUnlimitedQRCodeDTO.getPage());
        param.addProperty("check_path", getUnlimitedQRCodeDTO.isCheckPath());
        param.addProperty("env_version", getUnlimitedQRCodeDTO.getEnvVersion());
        param.addProperty("scene", getUnlimitedQRCodeDTO.getScene());

        byte[] bytes = HttpUtil.createPost(url).body(param.toString()).execute().bodyBytes();

        if (bytes.length < 500) {
            WxMaBaseErrorVo wxMaBaseErrorVo = JacksonUtil.from(new String(bytes), WxMaBaseErrorVo.class);
            if (null != wxMaBaseErrorVo) {
                checkAccessToken(wxMiniAppType, wxMaBaseErrorVo.getErrcode());

                throw new MyException(JSONUtil.toJsonStr(wxMaBaseErrorVo));
            }
        }

        return URLUtil.getDataUriBase64("image/png", Base64.encode(bytes));
    }

    /**
     * 校验AccessToken
     * @param wxMiniAppType
     * @param errCode
     */
    private void checkAccessToken(String wxMiniAppType, String errCode) {
        if (StrUtil.isNotBlank(errCode)) {
            if (StrUtil.equals("40001", errCode) || StrUtil.equals("40014", errCode) || StrUtil.equals("42001", errCode)) {
                redisTemplate.delete(String.format(CACHE_ACCESS_TOKEN_URL_KEY, wxMiniAppType));
            }
        }
    }
}