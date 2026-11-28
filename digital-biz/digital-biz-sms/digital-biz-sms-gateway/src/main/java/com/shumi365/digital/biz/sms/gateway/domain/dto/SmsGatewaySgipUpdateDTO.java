package com.shumi365.digital.biz.sms.gateway.domain.dto;

import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.utils.NumberUtil;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;

@Schema(description = "修改通道账号sgip协议参数")
@Data
public class SmsGatewaySgipUpdateDTO {

    @Schema(description = "通道编号")
    @NotBlank(message = "通道编号不能为空")
    private String gateway;

    @Schema(description = "接入IP")
    private String accessIp;

    @Schema(description = "接入端口")
    private String accessPort;

    @Schema(description = "企业代码")
    private String corpId;

    @Schema(description = "登录名")
    private String loginName;

    @Schema(description = "密码")
    private String loginPassword;

    @Schema(description = "业务代码")
    private String serviceType;

    @Schema(description = "服务代码")
    private String spNumber;

    @Schema(description = "节点编码")
    private String nodeId;

    @Schema(description = "连接数")
    private int socketCount;

    @Schema(description = "最大速率")
    private int speed;

    @Schema(description = "出口IP")
    private String egressIp;

    @Schema(description = "spIP")
    private String spIp;

    @Schema(description = "sp端口")
    private String spPort;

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

        if (StrUtil.isBlank(corpId)) {
            throw new MyException("企业代码不能为空");
        }
        corpId = corpId.trim();
        if (corpId.length() > 30) {
            throw new MyException("企业代码长度不能超过30字");
        }

        if (StrUtil.isBlank(loginName)) {
            throw new MyException("登录名不能为空");
        }
        loginName = loginName.trim();
        if (loginName.length() > 30) {
            throw new MyException("登录名长度不能超过30字");
        }

        if (StrUtil.isBlank(loginPassword)) {
            throw new MyException("密码不能为空");
        }
        loginPassword = loginPassword.trim();
        if (loginPassword.length() > 50) {
            throw new MyException("密码长度不能超过50字");
        }

        if (StrUtil.isNotBlank(serviceType)) {
            serviceType = serviceType.trim();
        }

        if (StrUtil.isBlank(spNumber)) {
            spNumber = "";
        } else {
            spNumber = spNumber.trim();
            if (spNumber.length() > 20) {
                throw new MyException("服务代码长度不能超过20位");
            }
            if (!NumberUtil.isNumeric(spNumber)) {
                throw new MyException("服务代码只能数字");
            }
        }

        if (StrUtil.isNotBlank(nodeId)) {
            nodeId = nodeId.trim();
        }

        if (socketCount <= 0) {
            socketCount = 1;
        }

        if (speed <= 0) {
            speed = 100;
        }

        if (StrUtil.isNotBlank(egressIp)) {
            egressIp = egressIp.trim();
        }

        if (StrUtil.isNotBlank(spIp)) {
            spIp = spIp.trim();
        }

        if (StrUtil.isNotBlank(spPort)) {
            spPort = spPort.trim();
        }
    }
}
