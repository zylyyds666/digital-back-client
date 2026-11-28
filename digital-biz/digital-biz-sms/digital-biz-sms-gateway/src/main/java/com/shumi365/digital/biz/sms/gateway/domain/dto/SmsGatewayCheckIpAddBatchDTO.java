package com.shumi365.digital.biz.sms.gateway.domain.dto;

import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.exception.MyException;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * 批量添加通道绑定ip
 */
@Schema(description = "批量添加通道绑定ip")
@Accessors(chain = true)
@Data
public class SmsGatewayCheckIpAddBatchDTO {

    @Schema(description = "通道编号")
    private String gateway;

    @Schema(description = "供应商ID")
    private Long supplierId;

    @Schema(description = "ips")
    private List<String> ips;

    /**
     * 检测参数
     */
    public void validate() {


        if (StrUtil.isBlank(gateway)) {
            throw new MyException("通道编号不能为空");
        }
    }
}
