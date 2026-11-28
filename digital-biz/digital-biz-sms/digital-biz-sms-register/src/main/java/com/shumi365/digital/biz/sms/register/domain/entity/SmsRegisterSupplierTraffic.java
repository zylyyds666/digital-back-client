package com.shumi365.digital.biz.sms.register.domain.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.shumi365.digital.core.base.BaseCheckEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Schema(description = "供应商实名引流表")
@Data
@EqualsAndHashCode(callSuper = false)
@TableName(value="sms_register_supplier_traffic")
public class SmsRegisterSupplierTraffic extends BaseCheckEntity {
    private static final long serialVersionUID = 1L;

    @Schema(description = "客户Id")
    private Long customerId;

    @Schema(description = "客户账号")
    private String account;

    @Schema(description = "签名编码")
    private String signCode;

    @Schema(description = "签名名称")
    private String signName;

    @Schema(description = "端口号")
    private String spNumber;


    @Schema(description = "短链")
    private String shortChain;

    @Schema(description = "是否金融借贷：否/是；短链不为空时，必填")
    private String financeLendFlag;

    @Schema(description = "长链")
    private String longChain;

    @Schema(description = "报备号码1")
    private String phoneNumberOne;

    @Schema(description = "报备号码2")
    private String phoneNumberTwo;

    @Schema(description = "证明材料附件")
    private String attachment;

    @Schema(description = "说明")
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
}