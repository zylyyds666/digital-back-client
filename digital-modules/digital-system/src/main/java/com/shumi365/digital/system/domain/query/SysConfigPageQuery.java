package com.shumi365.digital.system.domain.query;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import com.shumi365.digital.system.domain.entity.SysConfig;

/**
 * 系统参数分页查询
 */
@Schema(description = "系统参数分页查询")
@Data
public class SysConfigPageQuery extends AbstractPageQuery<SysConfig> {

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

    @Override
    public LambdaQueryWrapper addLambdaQueryCondition() {
        LambdaQueryWrapper<SysConfig> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.like(StrUtil.isNotBlank(configName), SysConfig::getConfigName, StrUtil.trim(configName));
        queryWrapper.eq(StrUtil.isNotBlank(configKey), SysConfig::getConfigKey, configKey);
        queryWrapper.like(StrUtil.isNotBlank(configValue), SysConfig::getConfigValue, StrUtil.trim(configValue));
        queryWrapper.eq(StrUtil.isNotBlank(configType), SysConfig::getConfigType, configType);
        queryWrapper.like(StrUtil.isNotBlank(remark), SysConfig::getRemark, StrUtil.trim(remark));

        queryWrapper.orderByDesc(SysConfig::getConfigKey);
        queryWrapper.orderByDesc(SysConfig::getCreateTime);

        return queryWrapper;
    }
}
