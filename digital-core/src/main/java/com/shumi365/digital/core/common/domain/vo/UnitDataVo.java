package com.shumi365.digital.core.common.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "数据大屏单位统计VO")
@Data
public class UnitDataVo {

    @Schema(description = "总数")
    private long total;

    @Schema(description = "三级医院数量")
    private long GLSJYY;

    @Schema(description = "二级医院数量")
    private long GLEJYY;

    @Schema(description = "社区卫生中心")
    private long SQWSZX;

    @Schema(description = "社会医疗机构")
    private long GGWSJG;

    @Schema(description = "其他医疗机构")
    private long QT;
}
