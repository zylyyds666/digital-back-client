package com.shumi365.digital.system.domain.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import com.shumi365.digital.core.base.BaseEntity;

/**
 * @author qun
 */
@Schema(description = "标签")
@Data
@TableName("sys_label")
public class SysLabel extends BaseEntity {
    private static final long serialVersionUID = 1L;

    @Schema(description = "标签")
    private String label;

    @Schema(description = "排序")
    private Integer sortNum;

    @Schema(description = "备注")
    private String remark;
}
