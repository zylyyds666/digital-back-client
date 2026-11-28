package com.shumi365.digital.system.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

/**
 * @author qun
 */
@Schema(description = "字典数据")
@Data
public class DictDataVo implements Serializable {
    private static final long serialVersionUID = 1L;

    @Schema(description = "字典标签")
    private String dictLabel;

    @Schema(description = "字典键值")
    private String dictValue;
}