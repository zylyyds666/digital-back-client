package com.shumi365.digital.biz.sms.gateway.domain.dto;

import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.exception.MyException;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;

@Schema(description = "修改通道账号http协议参数")
@Data
public class SmsGatewayHttpUpdateDTO {

    @Schema(description = "通道编号")
    @NotBlank(message = "通道编号不能为空")
    private String gateway;

    @Schema(description = "接入地址")
    private String accessUrl;

    @Schema(description = "接口账号")
    private String userName;

    @Schema(description = "接口密码")
    private String password;

    /**
     * 检测参数
     */
    public void validate() {
        if (StrUtil.isBlank(gateway)) {
            throw new MyException("通道编号不能为空");
        }

        if (StrUtil.isBlank(accessUrl)) {
            throw new MyException("接入地址不能为空");
        }
        accessUrl = accessUrl.trim();

        if (StrUtil.isBlank(userName)) {
            throw new MyException("用户名不能为空");
        }
        userName = userName.trim();
        if (userName.length() > 50) {
            throw new MyException("用户名长度不能超过50字");
        }

        if (StrUtil.isBlank(password)) {
            throw new MyException("密码不能为空");
        }
        password = password.trim();
        if (password.length() > 50) {
            throw new MyException("密码长度不能超过50字");
        }
    }
}
