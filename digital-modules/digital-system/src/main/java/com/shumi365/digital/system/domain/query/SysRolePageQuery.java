package com.shumi365.digital.system.domain.query;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import com.shumi365.digital.system.domain.entity.SysRole;

/**
 * 角色分页查询
 */
@Schema(description = "角色分页查询")
@Data
public class SysRolePageQuery extends AbstractPageQuery<SysRole> {

    @Schema(description = "角色名称")
    private String roleName;

    @Schema(description = "角色编码")
    private String roleCode;

    @Override
    public LambdaQueryWrapper addLambdaQueryCondition() {
        LambdaQueryWrapper<SysRole> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.like(StrUtil.isNotBlank(roleName), SysRole::getRoleName, StrUtil.trim(roleName));
        queryWrapper.eq(StrUtil.isNotBlank(roleCode), SysRole::getRoleName, roleCode);

        queryWrapper.orderByAsc(SysRole::getSortNum);
        queryWrapper.orderByDesc(SysRole::getCreateTime);

        return queryWrapper;
    }
}
