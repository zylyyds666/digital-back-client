package com.shumi365.digital.system.domain.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;
import com.shumi365.digital.core.base.BaseEntity;

/**
 * @author qun
 */
@Schema(description = "文件")
@Data
@Accessors(chain = true)
@TableName("sys_file")
public class SysFile extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @Schema(description = "原文件名")
    private String name;

    @Schema(description = "存储文件名")
    private String fKey;

    @Schema(description = "大小")
    @JsonSerialize(using = ToStringSerializer.class)
    private Long size;

    @Schema(description = "视频时长，单位秒，当为文件类型为视频时")
    @JsonSerialize(using = ToStringSerializer.class)
    private Long duration;

    @Schema(description = "文件类型")
    private String type;

    @Schema(description = "路径")
    private String url;

    @Schema(description = "存储位置 0本地 1七牛 2阿里 3腾讯 4MinIO")
    private String location;
}