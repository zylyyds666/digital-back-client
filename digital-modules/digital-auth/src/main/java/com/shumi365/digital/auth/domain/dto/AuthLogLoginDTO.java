package com.shumi365.digital.auth.domain.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import com.shumi365.digital.core.common.enums.YesOrNoStatusEnum;
import com.shumi365.digital.core.common.utils.SnowFlakeUtil;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.NotBlank;
import java.util.Date;

/**
 * 登录日志DTO
 */
@Data
public class AuthLogLoginDTO {

    private Long id = SnowFlakeUtil.nextId();

    @Schema(description = "创建者")
    private Long createBy;

    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Schema(description = "创建时间")
    private Date createTime;

    @Schema(description = "更新者")
    private Long updateBy;

    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Schema(description = "更新时间")
    private Date updateTime;

    @Schema(description = "删除标志 默认0")
    private Integer delFlag = YesOrNoStatusEnum.NO.getValue();

    @Schema(description = "日志类型 1登录日志 2退出日志")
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

    @Schema(description = "用户类型：1系统用户 2求职者用户 3单位用户 4院校用户")
    @NotBlank(message = "用户类型不能为空")
    private Integer userType;

    /**
     * 检测参数
     * @param
     */
    public void validate() {
    }
}
