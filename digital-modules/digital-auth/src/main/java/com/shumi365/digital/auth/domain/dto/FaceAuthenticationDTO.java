package com.shumi365.digital.auth.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;

@Schema(description = "人脸识别认证接口参数")
@Data
public class FaceAuthenticationDTO {

    @Schema(description = "人脸图片的base64编码")
    @NotBlank(message = "人脸图片不能为空")
    private String imageBase64;

    @Schema(description = "身份证号")
    @NotBlank(message = "身份证号不能为空")
    private String idCard;

    @Schema(description = "与身份证号相对应的姓名")
    @NotBlank(message = "姓名不能为空")
    private String name;

}
