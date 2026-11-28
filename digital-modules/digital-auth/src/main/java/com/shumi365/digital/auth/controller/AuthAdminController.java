package com.shumi365.digital.auth.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import com.shumi365.digital.auth.domain.dto.AuthAccountPasswordLoginDTO;
import com.shumi365.digital.auth.domain.dto.AuthMobileCaptchaLoginDTO;
import com.shumi365.digital.auth.domain.vo.AuthLoginVo;
import com.shumi365.digital.auth.service.IAuthService;
import com.shumi365.digital.core.common.annotation.LoginLog;
import com.shumi365.digital.core.common.domain.vo.Result;
import com.shumi365.digital.core.common.enums.LoginLogTypeEnum;
import com.shumi365.digital.core.common.enums.UserTypeEnum;
import com.shumi365.digital.core.common.utils.ResultUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

@Slf4j
@RestController
@Tag(name = "后台登录接口")
@RequestMapping("/auth/admin")
public class AuthAdminController {

    @Autowired
    private IAuthService authService;




    @LoginLog(name = "账号登录", type = LoginLogTypeEnum.USERNAME)
    @PostMapping("/loginByUsername")
    public Result<AuthLoginVo> loginByUsername(@RequestBody @Valid AuthAccountPasswordLoginDTO authAccountPasswordLoginDTO) {

        authAccountPasswordLoginDTO.setUserType(UserTypeEnum.SYSTEM.getValue());

        return ResultUtil.data(authService.loginByUsername(authAccountPasswordLoginDTO));
    }

    @LoginLog(name = "短信登录", type = LoginLogTypeEnum.SMS)
    @PostMapping("/loginByMobile")
    public Result<AuthLoginVo> loginByMobile(@RequestBody @Valid AuthMobileCaptchaLoginDTO authMobileCaptchaLoginDTO) {
        authMobileCaptchaLoginDTO.setUserType(UserTypeEnum.SYSTEM.getValue());

        return ResultUtil.data(authService.loginByMobile(authMobileCaptchaLoginDTO));
    }
}
