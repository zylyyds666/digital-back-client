package com.shumi365.digital.msg.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.shumi365.digital.core.base.BaseEntityVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

/**
 * @author qun
 */
@Schema(description = "短信日志VO")
@Data
public class SmsLogVo extends BaseEntityVo {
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