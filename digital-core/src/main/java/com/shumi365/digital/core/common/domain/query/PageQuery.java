package com.shumi365.digital.core.common.domain.query;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 分页参数
 * @author qun
 */
@Data
public abstract class PageQuery {

    @Schema(description = "页号，默认为1")
    private Integer pageNum = 1;

    @Schema(description = "页面大小，默认为10")
    private Integer pageSize = 10;
}
