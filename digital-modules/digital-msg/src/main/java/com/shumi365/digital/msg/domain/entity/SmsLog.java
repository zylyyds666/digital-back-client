package com.shumi365.digital.msg.domain.entity;

import com.baomidou.mybatisplus.annotation.FieldStrategy;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import com.shumi365.digital.core.base.BaseEntity;
import com.shumi365.digital.core.config.mybatisplus.CommonSm4CbcTypeHandler;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

/**
 * @author qun
 */
@Schema(description = "短信日志")
@Data
@TableName(value="sms_log", autoResultMap = true)
public class SmsLog extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @Schema(description = "短信平台Id")
    private Long smsPlatformId;

    @Schema(description = "短信平台类型")
    private String smsPlatformType;

    @Schema(description = "短信平台key")
    private String smsKey;

    @Schema(description = "业务类型：验证码等业务")
    private String businessType;

    @Schema(description = "手机号")
    @TableField(insertStrategy = FieldStrategy.IGNORED, updateStrategy = FieldStrategy.IGNORED, typeHandler = CommonSm4CbcTypeHandler.class)
    private String mobile;

    @Schema(description = "短信签名")
    private String signName;

    @Schema(description = "模板编码")
    private String templateCode;

    @Schema(description = "短信内容")
    private String content;

    @Schema(description = "请求参数")
    private String requestParam;

    @Schema(description = "响应参数")
    private String responseParam;

    @Schema(description = "提交状态：0成功 1失败")
    private Integer submitStatus;

    @Schema(description = "提交信息")
    private String submitMessage;

    @Schema(description = "提交响应key")
    private String submitKey;

    @Schema(description = "返回状态：0和DELIVRD成功 其他失败")
    private String returnStatus;

    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Schema(description = "返回时间")
    private Date returnTime;
}