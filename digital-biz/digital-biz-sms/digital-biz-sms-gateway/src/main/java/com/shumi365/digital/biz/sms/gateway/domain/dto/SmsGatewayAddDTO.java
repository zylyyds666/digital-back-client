package com.shumi365.digital.biz.sms.gateway.domain.dto;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.enums.ProtocolTypeEnum;
import com.shumi365.digital.core.common.exception.MyException;
import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.util.List;

/**
 * 添加通道
 */
@Schema(description = "添加通道")
@Data
public class SmsGatewayAddDTO {

    @Schema(description = "供应商ID")
    @NotNull(message = "供应商ID不能为空")
    private Long supplierId;

    @Schema(description = "通道名称")
    @NotBlank(message = "通道名称不能为空")
    @Size(max = 30, message = "通道名称长度不能超过30字")
    private String gatewayName;

    @Schema(description = "产品代码")
    @Hidden
    private String productCode;

    @Schema(description = "业务类型：字典business_type")
    @NotBlank(message = "业务类型不能为空")
    private String businessType;

    @Schema(description = "协议类型：cmpp2.0/cmpp3.0/sgip/smgp/http")
    @NotBlank(message = "协议类型不能为空")
    private String protocolType;

    @Schema(description = "说明")
    @Size(max = 500, message = "说明长度不能超过500字")
    private String remark;


    @Schema(description = "绑定IP，多个用英文逗号分隔")
    private List<String> checkIps;

    @Schema(description = "cmpp协议对象")
    private SmsGatewayCmppAddDTO cmppProtocol;

    @Schema(description = "sgip协议对象")
    private SmsGatewaySgipAddDTO sgipProtocol;

    @Schema(description = "smgp协议对象")
    private SmsGatewaySmgpAddDTO smgpProtocol;

    @Schema(description = "http协议对象")
    private SmsGatewayHttpAddDTO httpProtocol;

    /**
     * 检测参数
     */
    public void validate() {
        if (ObjUtil.isNull(supplierId)) {
            throw new MyException("供应商ID不能为空");
        }

        if (StrUtil.isBlank(gatewayName)) {
            throw new MyException("通道名称不能为空");
        }
        gatewayName = gatewayName.trim();
        if (gatewayName.length() > 30) {
            throw new MyException("通道名称长度不能超过30字");
        }

        if (StrUtil.isBlank(productCode)) {
            throw new MyException("产品类型不能为空");
        }
        productCode = productCode.trim();

        if (StrUtil.isBlank(businessType)) {
            throw new MyException("业务类型不能为空");
        }
        businessType = businessType.trim();

        if (StrUtil.isNotBlank(remark)) {
            remark = remark.trim();
        }

        if (ProtocolTypeEnum.cmpp20.getValue().equals(protocolType)
                || ProtocolTypeEnum.cmpp30.getValue().equals(protocolType)) {
            if (null == cmppProtocol) {
                throw new MyException("cmpp协议参数不能为空");
            }
            cmppProtocol.validate();
        } else if (ProtocolTypeEnum.sgip.getValue().equals(protocolType)) {
            if (null == sgipProtocol) {
                throw new MyException("sgip协议参数不能为空");
            }
            sgipProtocol.validate();
        } else if (ProtocolTypeEnum.smgp.getValue().equals(protocolType)) {
            if (null == smgpProtocol) {
                throw new MyException("smgp协议参数不能为空");
            }
            smgpProtocol.validate();
        } else if (ProtocolTypeEnum.http.getValue().equals(protocolType)) {
            if (null == httpProtocol) {
                throw new MyException("http协议参数不能为空");
            }
            httpProtocol.validate();
        } else {
            throw new MyException("不支持的协议：" + protocolType);
        }
    }
}
