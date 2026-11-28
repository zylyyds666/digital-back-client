package com.shumi365.digital.biz.sms.core.basic.domain.dto;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.exception.MyException;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

@Schema(description = "文本短信账号号码红名单修改参数")
@Data
public class TextSmsAccountMobileRedUpdateDTO {

    @Schema(description = "id")
    @NotNull(message = "id不能为空")
    private Long id;

    @Schema(description = "通道编号")
    @NotBlank(message = "通道编号不能为空")
    private String gateway;

    @Schema(description = "描述")
    @Size(max = 100, message = "描述长度不能超过100字")
    private String remark;

    /**
     * 检测参数
     * @param
     */
    public void validate() {
        if (ObjUtil.isNull(id)) {
            throw new MyException("id不能为空");
        }
        if (StrUtil.isBlank(gateway)) {
            throw new MyException("通道编号不能为空");
        }
        if (StrUtil.isNotBlank(remark)) {
            remark = remark.trim();
            if (remark.length() > 100) {
                throw new MyException("描述长度不能超过100字");
            }
        }
    }
}
