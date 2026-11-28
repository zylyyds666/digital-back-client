package com.shumi365.digital.biz.sms.send.domain.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.shumi365.digital.core.base.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

/**
 * 短信群发任务主表
 */
@Schema(description = "短信群发任务主表")
@Data
@EqualsAndHashCode(callSuper = false)
@TableName(value = "sms_send_task", autoResultMap = true)
public class SmsSendTask extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @Schema(description = "客户Id")
    private Long customerId;

    @Schema(description = "短信账号ID")
    private String account;

    @Schema(description = "任务标题")
    private String title;

    @Schema(description = "签名ID")
    private Long signId;

    @Schema(description = "签名名称(冗余)")
    private String signName;

    @Schema(description = "模板编码")
    private String templateCode;

    @Schema(description = "短信内容")
    private String content;

    /** ========== 接收号码来源方式 ========== */
//    @Schema(description = "接收号码来源: MANUAL-手动输入, CONTACT_BOOK-通讯录, FILE_IMPORT-文件导入, VARIABLE_FILE-变量文件")
//    private String receiveType;

    /** ========== 发送类型: 区分普通/变量发送，参见 SmsSendTypeEnum ========== */
    @Schema(description = "发送类型: NORMAL-普通发送, VARIABLE-变量发送")
    private String sendType;

    /** ========== 定时相关 ========== */
    @Schema(description = "定时类型: IMMEDIATE-立即, ONCE-单次定时, CRON-循环定时")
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

    @Schema(description = "总执行次数(CRON模式下)")
    private Integer totalTimes;

    @Schema(description = "已执行次数")
    private Integer executedTimes;

    @Schema(description = "Quartz Job Key(用于暂停/恢复/取消)")
    private String jobKey;

    /** ========== 任务状态 ========== */
    @Schema(description = "任务状态: PENDING-待发送, SENDING-发送中, COMPLETED-已完成, CANCELED-已取消")
    private String taskStatus;

    /** ========== 统计信息 ========== */
    @Schema(description = "号码总数")
    private Integer totalCount;

    @Schema(description = "成功数")
    private Integer successCount;

    @Schema(description = "失败数")
    private Integer failCount;

    @Schema(description = "批次号(唯一标识)")
    private String batchNo;

    @Schema(description = "备注")
    private String remark;

    /**************** 非表字段 ***************************/
    @TableField(exist = false)
    @Schema(description = "账号名称")
    private String accountName;

    @TableField(exist = false)
    @Schema(description = "发送类型名称")
    private String sendTypeName;

    @TableField(exist = false)
    @Schema(description = "任务状态名称")
    private String taskStatusName;

}
