package com.shumi365.digital.biz.sms.register.domain.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.util.Date;

@Schema(description = "文本短信通道模板新增参数")
@Data
public class SmsRegisterSupplierTemplateAddDTO {

    @Schema(description = "通道编号")
    @NotBlank(message = "通道编号不能为空")
    private String gateway;

    @Schema(description = "模板编码")
    private String templateCode;

    @Schema(description = "模板名称")
    @NotBlank(message = "模板名称不能为空")
    @Size(max = 50, message = "模板名称长度不能超过50字")
    private String templateName;

    @Schema(description = "模板内容")
    @NotBlank(message = "模板内容不能为空")
    @Size(max = 500, message = "模板内容长度不能超过500字")
    private String templateContent;

    @Schema(description = "报备签名Id")
    @NotNull(message = "签名Id不能为空")
    private Long signId;

    @Schema(description = "签名名称")
    private String signName;

    @Schema(description = "模板类型：1-验证码 2-通知短信 3-推广短信")
    @NotBlank(message = "模板类型不能为空")
    private String bizType;

    @Schema(description = "变量模板：0-否 1-是")
    @NotNull(message = "变量模板不能为空")
    private Integer variableFlag;



    /**
     * 检测参数
     * @param
     */
    public void validate() {

    }
}
