package com.shumi365.digital.biz.sms.gateway.domain.dto;

import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.utils.NumberUtil;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;

@Schema(description = "修改通道账号cmpp协议参数")
@Data
public class SmsGatewayCmppUpdateDTO {

    @Schema(description = "通道编号")
    @NotBlank(message = "通道编号不能为空")
    private String gateway;

    @Schema(description = "接入IP")
    private String accessIp;

    @Schema(description = "接入端口")
    private String accessPort;

    @Schema(description = "企业代码")
    private String spId;

    @Schema(description = "用户名")
    private String userName;

    @Schema(description = "密码")
    private String sharedSecret;

    @Schema(description = "业务标识")
    private String serviceId;

    @Schema(description = "服务代码")
    private String srcId;

    @Schema(description = "连接数")
    private int socketCount;

    @Schema(description = "最大速率")
    private int speed;

    /**
     * 检测参数
     */
    public void validate() {
        if (StrUtil.isBlank(gateway)) {
            throw new MyException("通道编号不能为空");
        }

        if (StrUtil.isBlank(accessIp)) {
            throw new MyException("接入IP不能为空");
        }
        accessIp = accessIp.trim();

        if (StrUtil.isBlank(accessPort)) {
            throw new MyException("接入端口不能为空");
        }
        accessPort = accessPort.trim();

        if (StrUtil.isBlank(spId)) {
            throw new MyException("企业代码不能为空");
        }
        spId = spId.trim();
        if (spId.length() > 30) {
            throw new MyException("企业代码长度不能超过30字");
        }

        if (StrUtil.isBlank(userName)) {
            throw new MyException("用户名不能为空");
        }
        userName = userName.trim();
        if (userName.length() > 30) {
            throw new MyException("用户名长度不能超过30字");
        }

        if (StrUtil.isBlank(sharedSecret)) {
            throw new MyException("密码不能为空");
        }
        sharedSecret = sharedSecret.trim();
        if (sharedSecret.length() > 50) {
            throw new MyException("密码长度不能超过50字");
        }

        if (StrUtil.isNotBlank(serviceId)) {
            serviceId = serviceId.trim();
        }

        if (StrUtil.isBlank(srcId)) {
            srcId = "";
        } else {
            srcId = srcId.trim();
            if (srcId.length() > 20) {
                throw new MyException("服务代码长度不能超过20位");
            }
            if (!NumberUtil.isNumeric(srcId)) {
                throw new MyException("服务代码只能数字");
            }
        }

        if (socketCount <= 0) {
            socketCount = 1;
        }

        if (speed <= 0) {
            speed = 100;
        }
    }
}
