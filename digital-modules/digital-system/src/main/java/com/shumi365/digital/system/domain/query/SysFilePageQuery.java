package com.shumi365.digital.system.domain.query;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import com.shumi365.digital.system.domain.entity.SysFile;

/**
 * 文件分页查询
 */
@Schema(description = "文件分页查询")
@Data
public class SysFilePageQuery extends AbstractPageQuery<SysFile> {

    @Schema(description = "原文件名")
    private String name;

    @Schema(description = "存储文件名")
    private String fKey;

    @Schema(description = "文件类型")
    private String type;

    @Override
    public LambdaQueryWrapper<SysFile> addLambdaQueryCondition() {
        LambdaQueryWrapper<SysFile> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.like(StrUtil.isNotBlank(name), SysFile::getName, StrUtil.trim(name));
        queryWrapper.eq(StrUtil.isNotBlank(fKey), SysFile::getFKey, fKey);
        queryWrapper.eq(StrUtil.isNotBlank(type), SysFile::getType, type);

        queryWrapper.orderByDesc(SysFile::getCreateTime);

        return queryWrapper;
    }
}
