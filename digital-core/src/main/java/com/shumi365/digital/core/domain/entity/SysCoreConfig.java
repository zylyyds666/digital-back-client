package com.shumi365.digital.core.domain.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import com.shumi365.digital.core.base.BaseEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * @author qun
 */
@Data
@TableName("sys_config")
public class SysCoreConfig extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @Schema(description = "参数名称")
    private String configName;

    @Schema(description = "参数键名")
    private String configKey;

    @Schema(description = "参数键值")
    private String configValue;

    @Schema(description = "系统内置：Y是 N否")
    private String configType;

    @Schema(description = "备注")
    private String remark;

}
