package com.shumi365.digital.biz.sms.gateway.domain.dto;

import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.exception.MyException;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;

@Schema(description = "修改通道账号协议参数")
@Data
public class SmsGatewayProtocolUpdateDTO {

    @Schema(description = "通道编号")
    @NotBlank(message = "通道编号不能为空")
    private String gateway;

    @Schema(description = "http协议")
    private SmsGatewayHttpUpdateDTO httpProtocol;

    @Schema(description = "cmpp协议")
    private SmsGatewayCmppUpdateDTO cmppProtocol;

    @Schema(description = "sgip协议")
    private SmsGatewaySgipUpdateDTO sgipProtocol;

    @Schema(description = "smgp协议")
    private SmsGatewaySmgpUpdateDTO smgpProtocol;

    /**
     * 检测参数
     */
    public void validate() {
        if (StrUtil.isBlank(gateway)) {
            throw new MyException("通道编号不能为空");
        }
    }
}
