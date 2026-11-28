package com.shumi365.digital.biz.sms.core.basic.domain.dto;

import cn.hutool.core.util.ObjUtil;
import com.shumi365.digital.core.common.exception.MyException;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotNull;

@Schema(description = "修改短信状态码分类参数")
@Data
public class SmsStatusCategoryUpdateDTO extends SmsStatusCategoryAddDTO {

    @Schema(description = "id")
    @NotNull(message = "id不能为空")
    private Long id;

    /**
     * 检测参数
     */
    public void validate() {
        if (ObjUtil.isNull(id)) {
            throw new MyException("id不能为空");
        }

        super.validate();
    }
}
