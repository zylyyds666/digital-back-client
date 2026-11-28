package com.shumi365.digital.biz.sms.send.domain.vo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;
import java.util.List;

/**
 * 短信群发任务详情VO
 */
@Schema(description = "短信群发任务详情")
@Data
public class SmsSendTaskVO {

    @Schema(description = "主键ID")
    private Long id;

    @Schema(description = "客户Id")
    private Long customerId;

    @Schema(description = "短信账号ID")
    private String account;

    @Schema(description = "账号名称")
    private String accountName;

    @Schema(description = "任务标题")
    private String title;

    @Schema(description = "签名ID")
    private Long signId;

    @Schema(description = "签名名称")
    private String signName;

    @Schema(description = "模板编码")
    private String templateCode;

    @Schema(description = "短信内容")
    private String content;

    @Schema(description = "接收号码来源")
    private String receiveType;

    @Schema(description = "接收号码数")
    private Integer receiveCount;

    @Schema(description = "发送类型")
    private String sendType;

    // ========== 定时相关 ==========

    @Schema(description = "定时类型")
    private String scheduleType;

    @Schema(description = "单次定时时间")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date scheduledAt;

    @Schema(description = "Cron表达式")
    private String cronExpression;

    @Schema(description = "下次触发时间")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date nextFireTime;

    @Schema(description = "总执行次数")
    private Integer totalTimes;

    @Schema(description = "已执行次数")
    private Integer executedTimes;

    // ========== 统计信息 ==========

    @Schema(description = "任务状态")
    private String taskStatus;

    @Schema(description = "号码总数")
    private Integer totalCount;

    @Schema(description = "成功数")
    private Integer successCount;

    @Schema(description = "失败数")
    private Integer failCount;

    @Schema(description = "批次号")
    private String batchNo;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "创建时间")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    /**************** 非表字段 ***************************/

    @Schema(description = "发送进度(百分比)")
    @TableField(exist = false)
    private String progress;

    @Schema(description = "任务明细列表(查看详情时返回)")
    @TableField(exist = false)
    private List<SmsSendTaskItemVO> itemList;
}
