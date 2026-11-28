package com.shumi365.digital.record.sms.domain.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.shumi365.digital.core.common.utils.SnowFlakeUtil;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

@Schema(description = "短信返回状态码记录")
@Data
@TableName(value="record_sms_return_status")
public class RecordSmsReturnStatus implements Serializable {
    private static final long serialVersionUID = 1L;

    @Schema(description = "唯一标识")
    @TableId
    private Long id = SnowFlakeUtil.nextId();

    @Schema(description = "供应商ID")
    private Long supplierId;

    @Schema(description = "通道编号")
    private String gateway;

    @Schema(description = "通道批次ID")
    private String gatewayBatchId;

    @Schema(description = "通道模板编号")
    private String gatewayTemplateCode;

    @Schema(description = "通道服务代码")
    private String gatewayServiceCode;

    @Schema(description = "手机号")
    private String mobile;

    @Schema(description = "国家代码")
    private String countryCode;

    @Schema(description = "运营商：1-移动 2-联通 3-电信")
    private String operator;

    @Schema(description = "省份代码")
    private String provinceCode;

    @Schema(description = "城市代码")
    private String cityCode;

    @Schema(description = "终端号码")
    private String destNumber;

    @Schema(description = "返回状态：0-成功 1-失败")
    private Integer returnFlag;

    @Schema(description = "返回状态码")
    private String returnStatus;

    @Schema(description = "返回说明")
    private String returnMsg;

    @Schema(description = "返回时间")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date returnTime;

    @Schema(description = "返回延迟，单位秒")
    private Long returnDelay;

    @Schema(description = "分区字段")
    private String mmdd;


    @Schema(description = "产品代码")
    private String productCode;

    @Schema(description = "客户Id")
    private Long customerId;;

    @Schema(description = "客户账号")
    private String account;

    @Schema(description = "协议类型：cmpp2.0/http")
    private String protocolType;

    @Schema(description = "业务类型：字典值")
    private String businessType;

    @Schema(description = "消息ID")
    private String messageId;

    @Schema(description = "批次ID")
    private String batchId;

    @Schema(description = "模板编号")
    private String templateCode;

    @Schema(description = "服务代码")
    private String serviceCode;

    @Schema(description = "源号码")
    private String srcNumber;

    @Schema(description = "签名")
    private String signName;

    @Schema(description = "条数")
    private Integer counter;

    @Schema(description = "长短信标记：0-否 1-是")
    private Integer tpUdhi;

    @Schema(description = "长短信PID")
    private Integer tpPid;

    @Schema(description = "总条数")
    private Integer pkTotal;

    @Schema(description = "当前条数")
    private Integer pkNumber;

    @Schema(description = "定时时间")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date atTime;

    @Schema(description = "提交时间")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date submitTime;

    @Schema(description = "发送时间")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date sendTime;

    @Schema(description = "客户自定义ID")
    private String userRequestId;

    @Schema(description = "客户扩展")
    private String userExtend;



    @TableField(exist = false)
    @Schema(description = "业务类型名称")
    private String businessTypeName;

    @TableField(exist = false)
    @Schema(description = "国家代码名称")
    private String countryCodeName;

    @TableField(exist = false)
    @Schema(description = "省份名称")
    private String provinceCodeName;

    @TableField(exist = false)
    @Schema(description = "城市名称")
    private String cityCodeName;
}
