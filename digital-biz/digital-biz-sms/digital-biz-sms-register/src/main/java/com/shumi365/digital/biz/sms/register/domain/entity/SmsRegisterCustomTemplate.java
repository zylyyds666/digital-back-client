package com.shumi365.digital.biz.sms.register.domain.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.shumi365.digital.core.base.BaseCheckEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Schema(description = "客户实名模板表")
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("sms_register_custom_template")
public class SmsRegisterCustomTemplate extends BaseCheckEntity {

    @Schema(description = "客户Id")
    private Long customerId;

    @Schema(description = "客户账号")
    private String account;


    @Schema(description = "模板编码")
    private String templateCode;

    @Schema(description = "模板名称")
    private String templateName;

    @Schema(description = "模板内容")
    private String templateContent;

    @Schema(description = "签名Id")
    private Long signId;

    @Schema(description = "签名名称")
    private String signName;

    @Schema(description = "模板类型：1-验证码 2-通知短信 3-推广短信")
    private String bizType;

    @Schema(description = "变量模板：0-否 1-是")
    private Integer variableFlag;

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
}