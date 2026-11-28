package com.shumi365.digital.biz.sms.send.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import java.util.List;
import java.util.Map;

@Schema(description = "短信群发任务新增参数")
@Data
public class SmsSendTaskAddDTO {

    @Schema(description = "短信账号ID")
    private String account;

    @Schema(description = "任务标题")
    @NotBlank(message = "任务标题不能为空")
    @Size(max = 100, message = "标题长度不能超过100字")
    private String title;

    @Schema(description = "签名ID")
    @NotNull(message = "请选择签名")
    private Long signId;

    @Schema(description = "模板编码")
    private String templateCode;

    @Schema(description = "短信内容")
    @NotBlank(message = "短信内容不能为空")
    @Size(max = 500, message = "短信内容长度不能超过500字")
    private String content;

    // ========== 接收号码 ==========




    @Schema(description = "通讯录分组ID列表(receiveType=CONTACT_BOOK时传入)")
    private List<Long> groupIds;

    @Schema(description = "代发唯一标识(后端据此查询有效手机号)")
    private Long uniqueKey;

    @Schema(description = "接收手机号列表(手动输入/通讯录/文件导入模式通用)")
    private List<String> mobileList;

    @Schema(description = "变量内容JSON列表(变量发送/文件导入模式), 每个元素含mobile和变量键值对")
    private List<Map<String, String>> variableDataList;

    // ========== 发送类型 ==========

    @Schema(description = "发送类型: NORMAL-普通发送, VARIABLE-变量发送")
    private String sendType = "NORMAL";

    // ========== 定时相关 ==========

    @Schema(description = "定时类型: IMMEDIATE-立即, ONCE-仅一次, CRON-每天该时段")
    private String scheduleType = "IMMEDIATE";

    @Schema(description = "定时时间(ONCE时传完整日期时间如2026-05-13 18:49:45, CRON时传时分秒即可如06:06:06)")
    private String scheduledAt;

    @Schema(description = "总执行次数(CRON模式下有效)")
    private Integer totalTimes;

    // ========== 其他 ==========

    @Schema(description = "备注")
    @Size(max = 200, message = "备注长度不能超过200字")
    private String remark;
}
