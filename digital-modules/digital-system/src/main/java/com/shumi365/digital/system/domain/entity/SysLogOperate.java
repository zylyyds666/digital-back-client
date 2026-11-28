package com.shumi365.digital.system.domain.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import com.shumi365.digital.core.base.BaseEntity;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

/**
 * @author qun
 */
@Schema(description = "操作日志")
@Data
@TableName("sys_log_operate")
public class SysLogOperate extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @Schema(description = "日志标题")
    private String title;

    @Schema(description = "日志类型")
    private String logType;

    @Schema(description = "请求URI")
    private String requestUri;

    @Schema(description = "请求方式")
    private String requestMethod;

    @Schema(description = "请求参数")
    private String requestParam;

    @Schema(description = "ip")
    private String ip;

    @Schema(description = "操作地点")
    private String address;

    @Schema(description = "设备类型")
    private String device;

    @Schema(description = "浏览器类型")
    private String browser;

    @Schema(description = "操作系统")
    private String os;

    @Schema(description = "User Agent")
    private String userAgent;

    @Schema(description = "花费时间")
    private Integer costTime;

    @Schema(description = "操作状态（0成功 1失败）")
    private String status;

    @Schema(description = "提示消息")
    private String message;

    @Schema(description = "用户账号")
    private String username;

    @Schema(description = "用户类型")
    private Integer userType;

    @Schema(description = "签名数据")
    private String signData;

}
