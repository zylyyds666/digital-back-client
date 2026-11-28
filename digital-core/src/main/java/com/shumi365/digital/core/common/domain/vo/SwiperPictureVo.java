package com.shumi365.digital.core.common.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

/**
 * 轮播图VO
 */
@Data
@Accessors(chain = true)
public class SwiperPictureVo implements Serializable {

    @Schema(description = "标题")
    private String title;

    @Schema(description = "封面链接")
    private String coverPath;

    @Schema(description = "是否内链：0否1是")
    private int frameFlag;

    @Schema(description = "跳转链接，外链时必填")
    private String url;

    @Schema(description = "组件地址")
    private String path;

    @Schema(description = "组件")
    private String component;

    @Schema(description = "参数key")
    private String paramKey;

    @Schema(description = "参数，内链时必填")
    private String params;

    @Schema(description = "开始日期")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date startDate;

    @Schema(description = "结束日期")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date endDate;

    @Schema(description = "设备类型：PC（PC端），MINI(微信小程序端)")
    private String deviceType;
}
