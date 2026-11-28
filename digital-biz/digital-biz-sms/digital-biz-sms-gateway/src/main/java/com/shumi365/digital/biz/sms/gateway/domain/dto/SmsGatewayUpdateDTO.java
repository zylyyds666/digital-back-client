package com.shumi365.digital.biz.sms.gateway.domain.dto;

import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.exception.MyException;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

@Schema(description = "修改通道账号")
@Data
public class SmsGatewayUpdateDTO {

    @Schema(description = "通道编号")
    @NotBlank(message = "通道编号不能为空")
    private String gateway;

    @Schema(description = "通道名称")
    @NotBlank(message = "通道名称不能为空")
    @Size(max = 30, message = "通道名称长度不能超过30字")
    private String gatewayName;

    @Schema(description = "业务类型：字典")
    @NotBlank(message = "业务类型不能为空")
    private String businessType;

    @Schema(description = "说明")
    @Size(max = 500, message = "说明长度不能超过500字")
    private String remark;

    /**
     * 检测参数
     */
    public void validate() {
        if (StrUtil.isBlank(gateway)) {
            throw new MyException("通道编号不能为空");
        }
        if (StrUtil.isBlank(gatewayName)) {
            throw new MyException("通道名称不能为空");
        }
        if (gatewayName.length() > 30) {
            throw new MyException("通道名称长度不能超过30字");
        }

        if (StrUtil.isNotBlank(remark)) {
            remark = remark.trim();
        }
    }
}
