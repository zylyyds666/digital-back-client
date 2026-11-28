package com.shumi365.digital.biz.sms.gateway.domain.dto;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.exception.MyException;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Schema(description = "修改通道运营商")
@Data
public class SmsGatewayOperatorUpdateDTO {

    @Schema(description = "通道编号")
    @NotBlank(message = "通道编号不能为空")
    private String gateway;

    @Schema(description = "移动状态：0-启用 1-禁用")
    @NotNull(message = "移动状态不能为空")
    private Integer statusCm;

    @Schema(description = "联通状态：0-启用 1-禁用")
    @NotNull(message = "联通状态不能为空")
    private Integer statusCu;

    @Schema(description = "电信状态：0-启用 1-禁用")
    @NotNull(message = "电信状态不能为空")
    private Integer statusCt;

    /**
     * 检测参数
     */
    public void validate() {
        if (StrUtil.isBlank(gateway)) {
            throw new MyException("通道编号不能为空");
        }
        if (ObjUtil.isNull(statusCm)) {
            throw new MyException("移动状态不能为空");
        }
        if (ObjUtil.isNull(statusCu)) {
            throw new MyException("联通状态不能为空");
        }
        if (ObjUtil.isNull(statusCt)) {
            throw new MyException("电信状态不能为空");
        }
    }
}
