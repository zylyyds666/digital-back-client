package com.shumi365.digital.biz.sms.register.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

@Schema(description = "通讯录联系组修改参数")
@Data
public class SmsRegisterCustomContactGroupUpdateDTO {

    @Schema(description = "id")
    @NotNull(message = "id不能为空")
    private Long id;

    @Schema(description = "父级分组ID(0=顶级)")
    private Long parentId;

    @Schema(description = "分组名称")
    @NotBlank(message = "分组名称不能为空")
    @Size(max = 50, message = "分组名称长度不能超过50字")
    private String groupName;

    @Schema(description = "排序号")
    private Integer sortOrder;
}
