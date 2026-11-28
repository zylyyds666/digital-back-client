package com.shumi365.digital.biz.sms.register.domain.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.shumi365.digital.core.base.BaseCheckEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;
import java.util.List;

@Schema(description = "客户实名签名表")
@Data
@EqualsAndHashCode(callSuper = false)
@TableName(value = "sms_register_custom_sign")
public class SmsRegisterCustomSign extends BaseCheckEntity {
    private static final long serialVersionUID = 1L;

    @Schema(description = "客户Id")
    private Long customerId;

    @Schema(description = "客户账号")
    private String account;

    @Schema(description = "签名编码")
    private String signCode;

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

    @Schema(description = "场景说明")
    private String remark;

    @Schema(description = "移动运营商报备结果：0-未报备 1-报备中 2-报备成功 3-报备失败 5-报备失效")
    private String operatorCmStatus;

    @Schema(description = "移动运营商报备说明")
    private String operatorCmMsg;

    @Schema(description = "移动运营商报备结果时间")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date operatorCmTime;

    @Schema(description = "联通运营商报备结果：0-未报备 1-报备中 2-报备成功 3-报备失败 5-报备失效")
    private String operatorCuStatus;

    @Schema(description = "联通运营商报备说明")
    private String operatorCuMsg;

    @Schema(description = "联通运营商报备结果时间")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date operatorCuTime;

    @Schema(description = "电信运营商报备结果：0-未报备 1-报备中 2-报备成功 3-报备失败 5-报备失效")
    private String operatorCtStatus;

    @Schema(description = "电信运营商报备说明")
    private String operatorCtMsg;

    @Schema(description = "电信运营商报备结果时间")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date operatorCtTime;


    @Schema(description = "更多资料")
    @TableField(exist = false)
    private List<SmsRegisterCustomSignAttachment> additionalMaterials;


    @Schema(description = "企业名称")
    @TableField(exist = false)
    private String companyName;
}
