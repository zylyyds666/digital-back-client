package com.shumi365.digital.core.common.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

@Schema(description = "数据大屏统计VO")
@Data
@Accessors(chain = true)
public class CountItemVo {

    @Schema(description = "名称")
    private String label;

    @Schema(description = "数值")
    private long value;

    @Schema(description = "类型")
    private String  type;

    @Schema(description = "key")
    private String key;
}
