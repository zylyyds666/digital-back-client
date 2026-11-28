package com.shumi365.digital.biz.sms.account.domain.vo;

import com.shumi365.digital.core.domain.vo.AreaTreeVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Schema(description = "地区VO")
@Data
public class SmsAccountAreaVo {

    @Schema(description = "客户账号")
    private String account;

    @Schema(description = "可用地区列表")
    List<AreaTreeVo> enableAreaList;

    @Schema(description = "屏蔽地区列表")
    List<AreaTreeVo> disableAreaList;
}
