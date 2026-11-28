package com.shumi365.digital.system.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

/**
 * @author qun
 */
@Schema(description = "用户消息VO")
@Data
public class SysUserMessageVo {
    private static final long serialVersionUID = 1L;

    @Schema(description = "用户消息id")
    private Long id;

    @Schema(description = "消息id")
    private Long messageId;

    @Schema(description = "类型")
    private String type;

    @Schema(description = "标题")
    private String title;

    @Schema(description = "内容")
    private String content;

    @Schema(description = "用户id")
    private Long userId;

    @Schema(description = "是否已读：0否1是")
    private Integer readFlag;

    @Schema(description = "状态：0正常，1删除（回收站）")
    private Integer status;

    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Schema(description = "创建时间")
    private Date createTime;


}