package com.shumi365.digital.biz.sms.register.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

@Schema(description = "通讯录联系人修改参数")
@Data
public class SmsRegisterCustomContactUpdateDTO {

    @Schema(description = "id")
    @NotNull(message = "id不能为空")
    private Long id;

    @Schema(description = "所属分组ID(不传或null为未分组)")
    private Long groupId;

    @Schema(description = "联系人姓名")
    @NotBlank(message = "联系人姓名不能为空")
    @Size(max = 50, message = "联系人姓名长度不能超过50字")
    private String contactName;

    @Schema(description = "手机号")
    @NotBlank(message = "手机号不能为空")
    @Size(max = 20, message = "手机号长度不能超过20位")
    private String phone;

    @Schema(description = "公司名称")
    @Size(max = 100, message = "公司名称长度不能超过100字")
    private String companyName;

    @Schema(description = "担任职务")
    @Size(max = 50, message = "担任职务长度不能超过50字")
    private String position;

    @Schema(description = "QQ号")
    @Size(max = 30, message = "QQ号长度不能超过30位")
    private String qq;

    @Schema(description = "邮箱")
    @Size(max = 100, message = "邮箱长度不能超过100位")
    private String email;
}
