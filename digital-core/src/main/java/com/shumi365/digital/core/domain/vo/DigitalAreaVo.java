package com.shumi365.digital.core.domain.vo;

import com.baomidou.mybatisplus.annotation.TableId;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Schema(description = "地区VO")
@Data
public class DigitalAreaVo {

    @Schema(description = "客户账号")
    @TableId
    private String account;

    @Schema(description = "通道编号")
    @TableId
    private String gateway;
    @Schema(description = "可用地区列表")
    List<AreaTreeVo> enableAreaList;

    @Schema(description = "屏蔽地区列表")
    List<AreaTreeVo> disableAreaList;
}
