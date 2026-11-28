package com.shumi365.digital.auth.domain.dto;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;
import com.shumi365.digital.core.common.enums.AuthDeviceTypeEnum;
import com.shumi365.digital.core.common.enums.UserTypeEnum;
import com.shumi365.digital.core.common.enums.WxMiniAppTypeEnum;
import com.shumi365.digital.core.common.exception.MyException;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * 获取不限制的小程序码参数
 */
@Schema(description = "获取不限制的小程序码参数")
@Accessors(chain = true)
@Data
public class AuthGetUnlimitedQRCodeDTO {

    @Schema(description = "手机号获取凭证code")
    @NotBlank(message = "手机号获取凭证code不能为空")
    private String code;

    @Schema(description = "设备类型：不填默认为PC（pc端）、MINI（微信小程序）")
    @Hidden
    private String deviceType;

    @Schema(description = "用户类型：2求职者用户 3单位用户 4院校用户")
    @NotNull(message = "用户类型不能为空")
    private Integer userType;

    @Schema(description = "微信小程序类型：person求职者用户 unit单位用户 university院校用户")
    @Hidden
    private String wxMiniAppType;

    /**
     * 检测参数
     * @param
     */
    public void validate() {
        if (StrUtil.isBlank(code)) {
            throw new MyException("手机号获取凭证code不能为空");
        }
        if (ObjUtil.isNull(deviceType)) {
            deviceType = AuthDeviceTypeEnum.PC.getValue();
        } else {
            AuthDeviceTypeEnum.validate(deviceType);
        }
        if (ObjUtil.isNull(userType)) {
            throw new MyException("用户类型不能为空");
        }
        UserTypeEnum.validate(userType);

        if (ObjUtil.equal(UserTypeEnum.UNIT.getValue(), userType)) {
            wxMiniAppType = WxMiniAppTypeEnum.unit.getValue();
        } else if (ObjUtil.equal(UserTypeEnum.AGENT.getValue(), userType)) {
            wxMiniAppType = WxMiniAppTypeEnum.university.getValue();
        } else {
            throw new MyException("不支持的微信小程序类型");
        }
    }
}
