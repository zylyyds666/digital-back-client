package com.shumi365.digital.auth.service;

import com.shumi365.digital.auth.domain.dto.*;
import com.shumi365.digital.auth.domain.vo.*;

/**
 * 登录鉴权管理接口
 * @author qun
 */
public interface IAuthService  {

    /**
     * 获取图片验证码
     * @return
     */
    AuthPictureCodeVo captchaImage();

    /**
     * 获取短信验证码
     * @return
     */
    AuthPhoneCodeVo captchaSms(AuthPhoneCaptchaDTO authPhoneCaptchaDTO);

    /**
     * 手机验证码注册用户
     * @param authRegisterByPhoneDTO
     */
    void registerByPhone(AuthRegisterByPhoneDTO authRegisterByPhoneDTO);

    /**
     * 用户名密码登录
     * @param authAccountPasswordLoginDTO
     */
    AuthLoginVo loginByUsername(AuthAccountPasswordLoginDTO authAccountPasswordLoginDTO);

    /**
     * 手机验证码登录
     * @param authMobileCaptchaLoginDTO
     */
    AuthLoginVo loginByMobile(AuthMobileCaptchaLoginDTO authMobileCaptchaLoginDTO);

    /**
     * 手机验证码登录并且自动注册
     * @param authMobileCaptchaLoginDTO
     */
    AuthLoginVo loginAndRegisterByMobile(AuthMobileCaptchaLoginDTO authMobileCaptchaLoginDTO);

    /**
     * 小程序一键登录并且自动注册
     * @param authMiniMobileLoginDTOe
     */
    AuthLoginVo xcxLogin(AuthMiniMobileLoginDTO authMiniMobileLoginDTOe);

    /**
     * 小程序授权登录
     *
     * @param userId
     * @param uuid
     */
    void xcxAuthorizationLogin(Long userId, String uuid);

    /**
     * 获取小程序登录码
     * @param userType 用户类型
     * @return
     */
    AuthLoginQRCodeVo getMiniAppLoginQRCode(Integer userType);

    /**
     * 获取小程序登录码扫码结果
     * @param uuid
     * @return
     */
    AuthLoginQRCodeResultVo getMiniAppLoginQRCodeResult(String uuid);

    /**
     * 修改扫码状态
     * @param uuid
     * @return
     */
    void updateScanQRCodesState(String uuid);

    /**
     * 根据用户id和用户类型查询
     * @param userId
     * @return
     */
    LoginUser findByUserId(Long userId);

    /**
     * 根据用户名和用户类型查询
     * @param username
     * @param userType
     * @return
     */
    LoginUser findByUsername(String username, Integer userType);

    /**
     * 根据手机号和用户类型查询
     * @param mobile
     * @param userType
     * @return
     */
    LoginUser findByMobile(String mobile, Integer userType);

    /**
     * 根据邮箱和用户类型查询
     * @param email
     * @param userType
     * @return
     */
    LoginUser findByEmail(String email, Integer userType);

    /**
     * 重置密码
     * @param authFindPasswordByPhoneDTO
     */
    void resetPasswordByMobile(AuthFindPasswordByPhoneDTO authFindPasswordByPhoneDTO);

    /**
     * 更新密码
     * @param authUpdatePasswordDTO
     */
    void updatePasswordByUserId(AuthUpdatePasswordDTO authUpdatePasswordDTO);

    /**
     * 更新手机号
     * @param authUpdatePhoneDTO
     */
    void updatePhoneByUserId(AuthUpdatePhoneDTO authUpdatePhoneDTO);

    /**
     * 更新登录用户
     * @param authUpdateLoginUserDTO
     */
    void updateLoginUser(AuthUpdateLoginUserDTO authUpdateLoginUserDTO);

    /**
     * 保存登录日志
     * @param authLogLoginDTO
     */
    void saveLogLogin(AuthLogLoginDTO authLogLoginDTO);

    /**
     * 获取登录用户信息
     * @return
     */
    LoginUser getLoginUser();

}
