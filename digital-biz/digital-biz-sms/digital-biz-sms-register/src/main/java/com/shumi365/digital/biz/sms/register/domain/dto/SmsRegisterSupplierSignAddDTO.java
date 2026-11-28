package com.shumi365.digital.biz.sms.register.domain.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.util.Date;
import java.util.List;

@Schema(description = "文本短信通道签名新增参数")
@Data
public class SmsRegisterSupplierSignAddDTO {

    @Schema(description = "通道编号")
    @NotBlank(message = "通道编号不能为空")
    private String gateway;


    @Schema(description = "签名Id")
    private Long signId;

    @Schema(description = "签名名称")
    private String signName;

    @Schema(description = "适用场景：0-通用 1-验证码 2-通知短信 3-推广短信")
    private String scene;

    @Schema(description = "签名用途：useBySelf-自用、useByOther-他用")
    private String thirdParty;

    @Schema(description = "资质ID")
    private Long qualificationId;

    @Schema(description = "签名来源：1-企事业单位 2-已上线APP 3-已注册商标名")
    private String signSource;

    @Schema(description = "签名类型：0-账号签名 1-自定义")
    private Integer signType;

    @Schema(description = "ICP备案截图地址：签名来源为已上线APP填写")
    private String icpScreenshotUrl;

    @Schema(description = "ICP备案/许可证号：签名来源为已上线APP填写")
    private String icpLicenseNo;

    @Schema(description = "主办单位名称：签名来源为已上线APP填写")
    private String organizerName;

    @Schema(description = "APP服务名称：签名来源为已上线APP填写")
    private String appServiceName;

    @Schema(description = "APP应用商店连接：签名来源为已上线APP填写")
    private String domain;

    @Schema(description = "审核通过日期：签名来源为已上线APP填写")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date appCheckDate;



    @Schema(description = "商标详情截图地址：签名来源为已注册商标名")
    private String trademarkScreenshotUrl;


    @Schema(description = "商标注册号：签名来源为已注册商标名")
    private String trademarkRegNo;

    @Schema(description = "商标名称：签名来源为已注册商标名")
    private String trademarkName;

    @Schema(description = "申请人名称：签名来源为已注册商标名")
    private String applicantName;

    @Schema(description = "专用权起始日期：签名来源为已注册商标名")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date exclusiveRightStart;

    @Schema(description = "专用权结束日期：签名来源为已注册商标名")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date exclusiveRightEnd;


    @Schema(description = "委托授权书：签名用途为他用时需要")
    private String authorizationLetter;


    @Schema(description = "模板内容")
    private String templateContent;

    @Schema(description = "是否引流：0-否、1-是")
    private String trafficFlag;

    @Schema(description = "备注")
    @Size(max = 100, message = "备注长度不能超过100字")
    private String remark;

    @Schema(description = "更多资料")
    @Size(max = 6, message = "更多资料最多上传6个")
    List<Long> fileId;

    /**
     * 检测参数
     */
    public void validate() {

    }
}
