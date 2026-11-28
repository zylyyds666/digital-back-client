package com.shumi365.digital.biz.sms.gateway.domain.dto;

import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.exception.MyException;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "添加通道http")
@Data
public class SmsGatewayHttpAddDTO {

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
