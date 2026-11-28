package com.shumi365.digital.common.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import com.shumi365.digital.core.common.domain.vo.Result;
import com.shumi365.digital.core.common.domain.vo.TextSetting;
import com.shumi365.digital.core.common.enums.ConfigCategoryEnum;
import com.shumi365.digital.core.common.utils.ResultUtil;
import com.shumi365.digital.system.service.ISysConfigService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@Tag(name = "通用接口")
@RequestMapping("/common/config")
public class CommonConfigController {

    @Autowired
    private ISysConfigService sysConfigService;

    @Operation(summary = "获取用户协议")
    @GetMapping("/userAgreement")
    public Result<TextSetting> userAgreement() {
        return ResultUtil.data(sysConfigService.selectTextSettingByConfigKey(ConfigCategoryEnum.SYS_USER_AGREEMENT.getValue()));
    }

    @Operation(summary = "获取隐私协议")
    @GetMapping("/privacyAgreement")
    public Result<TextSetting> privacyAgreement() {
        return ResultUtil.data(sysConfigService.selectTextSettingByConfigKey(ConfigCategoryEnum.SYS_PRIVACY_AGREEMENT.getValue()));
    }

    @Operation(summary = "获取关于我们")
    @GetMapping("/aboutUs")
    public Result<TextSetting> aboutUs() {
        return ResultUtil.data(sysConfigService.selectTextSettingByConfigKey(ConfigCategoryEnum.SYS_ABOUT_US.getValue()));
    }

    @Operation(summary = "获取微信公众号图片")
    @GetMapping("/wechatOfficialAccount")
    public Result<TextSetting> wechatOfficialAccount() {
        return ResultUtil.data(sysConfigService.selectTextSettingByConfigKey(ConfigCategoryEnum.WECHAT_OFFICIAL_ACCOUNT.getValue()));
    }


}
