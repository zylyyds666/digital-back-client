package com.shumi365.digital.biz.sms.gateway.domain.dto;

import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.exception.MyException;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * 添加接口账号参数
 */
@Schema(description = "添加通道地区")
@Data
public class SmsGatewayAreaAddDTO {

    @Schema(description = "通道编号")
    @NotBlank(message = "通道编号不能为空")
    private String gateway;

    @Schema(description = "可用地区，多个英文逗号分隔")
    private String enableArea;

    @Schema(description = "屏蔽地区，多个英文逗号分隔")
    private String disableArea;

    /**
     * 检测参数
     */
    public void validate() {
        if (StrUtil.isBlank(gateway)) {
            throw new MyException("通道编号不能为空");
        }
    }
}
