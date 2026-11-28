package com.shumi365.digital.biz.sms.gateway.domain.dto;


import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.utils.IpUtil;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotBlank;

/**
 * 添加通道绑定ip
 */
@Schema(description = "添加通道绑定ip")
@Accessors(chain = true)
@Data
public class SmsGatewayCheckIpAddDTO {

    @Schema(description = "通道编号")
    @NotBlank(message = "通道编号不能为空")
    private String gateway;

    @Schema(description = "供应商ID")
    private Long supplierId;

    @Schema(description = "ip")
    @NotBlank(message = "ip不能为空")
    private String ip;

    /**
     * 检测参数
     */
    public void validate() {
        if (StrUtil.isBlank(gateway)) {
            throw new MyException("客户账号不能为空");
        }
        gateway = gateway.trim();

        if (StrUtil.isBlank(ip)) {
            throw new MyException("ip不能为空");
        }
        if (!IpUtil.isValidIpv4(ip)) {
            throw new MyException("ip格式错误：" + ip);
        }
        ip = ip.trim();

    }
}
