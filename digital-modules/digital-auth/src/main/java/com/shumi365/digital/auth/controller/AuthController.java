package com.shumi365.digital.auth.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import com.shumi365.digital.auth.domain.dto.*;
import com.shumi365.digital.auth.domain.vo.AuthLoginVo;
import com.shumi365.digital.auth.domain.vo.AuthPhoneCodeVo;
import com.shumi365.digital.auth.domain.vo.AuthPictureCodeVo;
import com.shumi365.digital.auth.domain.vo.LoginUser;
import com.shumi365.digital.auth.service.IAuthService;
import com.shumi365.digital.auth.utils.LoginUtil;
import com.shumi365.digital.core.common.annotation.LoginLog;
import com.shumi365.digital.core.common.domain.vo.Result;
import com.shumi365.digital.core.common.enums.LoginLogTypeEnum;
import com.shumi365.digital.core.common.enums.UserTypeEnum;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.utils.ResultUtil;
import com.shumi365.digital.core.common.utils.ValidateUtil;
import com.shumi365.digital.system.domain.vo.SysUserVo;
import com.shumi365.digital.system.service.ISysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@Slf4j
@RestController
@Tag(name = "注册登录接口（个人/单位/院校）")
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private IAuthService authService;

    @Autowired
    private ISysUserService sysUserService;


    @Operation(summary = "获取图片验证码")
    @GetMapping("/captcha/image")
    public Result<AuthPictureCodeVo> captchaImage() {

        return ResultUtil.data(authService.captchaImage());
    }

    @Operation(summary = "获取短信验证码")
    @LoginLog(name = "获取短信验证码", type = LoginLogTypeEnum.GET_CAPTCHA_SMS)
    @GetMapping("/captcha/sms")
    public Result<AuthPhoneCodeVo> captchaSms(@Valid AuthPhoneCaptchaDTO authPhoneCaptchaDTO) {

        return ResultUtil.data(authService.captchaSms(authPhoneCaptchaDTO));
    }

    @Operation(summary = "后台登录获取短信验证码")
    @LoginLog(name = "后台登录获取短信验证码", type = LoginLogTypeEnum.GET_CAPTCHA_SMS)
    @GetMapping("/captcha/loginSms")
    public Result<AuthPhoneCodeVo> captchaLoginSms(@Valid AuthUserCaptchaDTO authUserCaptchaDTO) {
        AuthPhoneCaptchaDTO authPhoneCaptchaDTO = new AuthPhoneCaptchaDTO();
        authPhoneCaptchaDTO.setCaptchaCode(authUserCaptchaDTO.getCaptchaCode());
        authPhoneCaptchaDTO.setCaptchaCodeKey(authUserCaptchaDTO.getCaptchaCodeKey());
        if (ValidateUtil.isMobile(authUserCaptchaDTO.getUsername())) {
            authPhoneCaptchaDTO.setMobile(authUserCaptchaDTO.getUsername());
        } else {
            SysUserVo byUsername = sysUserService.findByUsername(UserTypeEnum.SYSTEM.getValue(), authUserCaptchaDTO.getUsername());
            if (null == byUsername) {
                throw new MyException("用户不存在");
            }
            authPhoneCaptchaDTO.setMobile(byUsername.getMobile());
        }
        return ResultUtil.data(authService.captchaSms(authPhoneCaptchaDTO));
    }


    @Operation(summary = "通过短信验证码注册用户")
    @LoginLog(name = "手机注册", type = LoginLogTypeEnum.PHONE_REGISTER)
    @PostMapping("/register")
    public Result<AuthLoginVo> registerByPhone(@RequestBody @Valid AuthRegisterByPhoneDTO authRegisterByPhoneDTO) {
        authService.registerByPhone(authRegisterByPhoneDTO);

        return ResultUtil.success("注册成功");
    }

    @Operation(summary = "账号登录")
    @LoginLog(name = "账号登录", type = LoginLogTypeEnum.USERNAME)
    @PostMapping("/login")
    public Result<AuthLoginVo> loginByUsername(@RequestBody @Valid AuthAccountPasswordLoginDTO authAccountPasswordLoginDTO) {

        return ResultUtil.data(authService.loginByUsername(authAccountPasswordLoginDTO));
    }

    @Operation(summary = "短信登录")
    @LoginLog(name = "短信登录", type = LoginLogTypeEnum.SMS)
    @PostMapping("/loginByMobile")
    public Result<AuthLoginVo> loginByMobile(@RequestBody @Valid AuthMobileCaptchaLoginDTO authMobileCaptchaLoginDTO) {

        return ResultUtil.data(authService.loginByMobile(authMobileCaptchaLoginDTO));
    }

    @Operation(summary = "短信登录并且自动注册")
    @LoginLog(name = "短信登录并且自动注册", type = LoginLogTypeEnum.SMS)
    @PostMapping("/loginAndRegisterByMobile")
    public Result<AuthLoginVo> loginAndRegisterByMobile(@RequestBody @Valid AuthMobileCaptchaLoginDTO authMobileCaptchaLoginDTO) {

        return ResultUtil.data(authService.loginAndRegisterByMobile(authMobileCaptchaLoginDTO));
    }

    @Operation(summary = "通过短信验证码找回密码")
    @LoginLog(name = "找回密码", type = LoginLogTypeEnum.RETRIEVE_PASSWORD)
    @PostMapping("/findPasswordByPhone")
    public Result<AuthLoginVo> findPasswordByPhone(@RequestBody @Valid AuthFindPasswordByPhoneDTO authFindPasswordByPhoneDTO) {
        authService.resetPasswordByMobile(authFindPasswordByPhoneDTO);

        return ResultUtil.success();
    }

    @Operation(summary = "修改密码")
    @LoginLog(name = "修改密码", type = LoginLogTypeEnum.UPDATE_PASSWORD)
    @PostMapping("/updatePassword")
    public Result<AuthLoginVo> findPasswordByPhone(@RequestBody @Valid AuthUpdatePasswordDTO authUpdatePasswordDTO) {

        authUpdatePasswordDTO.setUserId(LoginUtil.getLoginUserId());
        authService.updatePasswordByUserId(authUpdatePasswordDTO);

        return ResultUtil.success();

    }

    @Operation(summary = "修改手机号")
    @LoginLog(name = "修改手机号", type = LoginLogTypeEnum.UPDATE_MOBILE)
    @PostMapping("/updatePhone")
    public Result<AuthLoginVo> updatePhone(@RequestBody @Valid AuthUpdatePhoneDTO authUpdatePhoneDTO) {
        authUpdatePhoneDTO.setUserId(LoginUtil.getLoginUserId());

        authService.updatePhoneByUserId(authUpdatePhoneDTO);

        LoginUtil.logout();

        return ResultUtil.success("手机号修改成功，请重新登录");
    }

    @Operation(summary = "获取登录用户信息")
    @GetMapping("/userInfo")
    public Result<LoginUser> userInfo() {

        return ResultUtil.data(authService.getLoginUser());
    }
//
//    @Operation(summary = "")
//    @GetMapping("/md5")
//    public void md5111() {
//        List<SysUser> list = sysUserService.list();
//        if (null != list && list.size() > 0) {
//
//            for (SysUser sysUser:list){
//                sysUserService.update(new LambdaUpdateWrapper<SysUser>()
//                        .eq(SysUser::getId,sysUser.getId())
//                        .set(SysUser::getPassword,SmCryptoUtil.passwordEncryption("Ycx@1234")));
//            }
//        }
//    }


    @Operation(summary = "退出登录")
    @LoginLog(name = "退出登录", type = LoginLogTypeEnum.LOGOUT)
    @GetMapping("/logout")
    public Result<Object> logout(String device) {
        LoginUtil.logout();

        return ResultUtil.success("退出登录成功");
    }

}
