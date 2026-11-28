package com.shumi365.digital.core.common.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

@Schema(description = "通用计数比较VO")
@Data
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
public class CommonCompareCountVo implements Serializable {

    @Schema(description = "数量")
    private long count;

    @Schema(description = "比较数量")
    private long countCompare;

    @Schema(description = "0持平/1下降/2提高")
    private int judge;

    @Schema(description = "值")
    private String percentage;
}
