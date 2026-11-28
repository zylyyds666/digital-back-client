package com.shumi365.digital.auth.wxMiniApp.service;

import com.shumi365.digital.auth.domain.dto.GetUnlimitedQRCodeDTO;
import com.shumi365.digital.auth.wxMiniApp.domain.vo.WxMaPhoneNumberInfo;

/**
 * 微信管理接口
 * @author qun
 */
public interface IWxMiniAppService {

    /**
     * 获取access_token.
     */
    String GET_ACCESS_TOKEN_URL = "https://api.weixin.qq.com/cgi-bin/token?grant_type=client_credential&appid=%s&secret=%s";

    /**
     * 获取稳定版接口调用凭据
     */
    String GET_STABLE_ACCESS_TOKEN_URL = "https://api.weixin.qq.com/cgi-bin/stable_token ";

    /**
     * 获取手机号
     */
    String GET_PHONE_NUMBER_URL = "https://api.weixin.qq.com/wxa/business/getuserphonenumber?access_token=ACCESS_TOKEN";

    /**
     * 获取不限制的小程序码
     */
    String GET_UNLIMITED_QRCODE = "https://api.weixin.qq.com/wxa/getwxacodeunlimit?access_token=ACCESS_TOKEN";

    /**
     * 获取接口调用凭据
     *
     * 获取小程序全局唯一后台接口调用凭据，token有效期为7200s，开发者需要进行妥善保存
     *
     * @param wxMiniAppType
     * @return
     */
    String getAccessToken(String wxMiniAppType);

    /**
     * 刷新接口调用凭据
     *
     * 获取小程序全局唯一后台接口调用凭据，token有效期为7200s，开发者需要进行妥善保存
     *
     * @param wxMiniAppType
     * @return
     */
    String refreshAccessToken(String wxMiniAppType);

    /**
     * 获取手机号信息,基础库:2.21.2及以上
     *
     * 该接口需配合手机号快速验证或手机号实时验证能力一起使用，当用户同意后，可以通过 bindgetphonenumber 或 bindrealtimegetphonenumber 事件回调获取到动态令牌code，再调用该接口将code换取用户手机号。
     *
     * 注意：每个code只能使用一次，code的有效期为5min。
     *
     * @param wxMiniAppType
     * @param code 动态令牌
     * @return .
     */
    WxMaPhoneNumberInfo getPhoneNumber(String wxMiniAppType, String code);

    /**
     * 该接口用于获取小程序码，适用于需要的码数量极多的业务场景。通过该接口生成的小程序码，永久有效，数量暂无限制。 更多用法详见 获取小程序码。
     *
     * 如果调用成功，会直接返回图片二进制内容，如果请求失败，会返回 JSON 格式的数据。
     * POST 参数需要转成 JSON 字符串，不支持 form 表单提交。
     * 调用分钟频率受限（5000次/分钟），如需大量小程序码，建议预生成
     *
     *  @param getUnlimitedQRCodeDTO
     */
    String getUnlimitedQRCode(GetUnlimitedQRCodeDTO getUnlimitedQRCodeDTO);
}