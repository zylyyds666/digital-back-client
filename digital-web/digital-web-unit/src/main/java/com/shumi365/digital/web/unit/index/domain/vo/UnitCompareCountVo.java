package com.shumi365.digital.web.unit.index.domain.vo;

import com.shumi365.digital.core.common.domain.vo.CommonCompareCountVo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Schema(description = "首页计数比较VO")
@Data
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class UnitCompareCountVo {

    @Schema(description = "总提交发送量")
    private CommonCompareCountVo zts;

    @Schema(description = "发送成功量")
    private CommonCompareCountVo cgs;

    @Schema(description = "发送失败量")
    private CommonCompareCountVo sbs;

    @Schema(description = "未知数量")
    private CommonCompareCountVo wzs;
}
