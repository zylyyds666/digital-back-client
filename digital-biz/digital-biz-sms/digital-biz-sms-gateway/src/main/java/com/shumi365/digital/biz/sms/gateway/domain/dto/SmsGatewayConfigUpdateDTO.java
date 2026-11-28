package com.shumi365.digital.biz.sms.gateway.domain.dto;

import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.exception.MyException;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * 修改通道配置参数
 */
@Schema(description = "修改通道配置")
@Data
public class SmsGatewayConfigUpdateDTO {

    @Schema(description = "通道编号")
    @NotBlank(message = "通道编号不能为空")
    private String gateway;

    /**
     * 检测参数
     */
    public void validate() {
        if (StrUtil.isBlank(gateway)) {
            throw new MyException("通道编号不能为空");
        }
    }
}
