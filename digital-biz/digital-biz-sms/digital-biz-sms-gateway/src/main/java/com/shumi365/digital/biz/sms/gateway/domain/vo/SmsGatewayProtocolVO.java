package com.shumi365.digital.biz.sms.gateway.domain.vo;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.shumi365.digital.biz.sms.gateway.domain.entity.SmsGatewayCmpp;
import com.shumi365.digital.biz.sms.gateway.domain.entity.SmsGatewayHttp;
import com.shumi365.digital.biz.sms.gateway.domain.entity.SmsGatewaySgip;
import com.shumi365.digital.biz.sms.gateway.domain.entity.SmsGatewaySmgp;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Accessors(chain = true)
@Data
public class SmsGatewayProtocolVO implements Serializable {

    @Schema(description = "协议类型：cmpp2.0/cmpp3.0/sgip/smgp/http")
    private String protocolType;

    @Schema(description = "http协议")
    private SmsGatewayHttp httpProtocol;

    @Schema(description = "cmpp2.0协议/cmpp3.0协议")
    private SmsGatewayCmpp cmppProtocol;

    @Schema(description = "sgip协议")
    private SmsGatewaySgip sgipProtocol;

    @Schema(description = "smgp协议")
    private SmsGatewaySmgp smgpProtocol;
}
