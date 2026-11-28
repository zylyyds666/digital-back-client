package com.shumi365.digital.system.domain.query;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import com.shumi365.digital.system.domain.entity.SysProduct;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "产品分页查询")
@Data
public class SysProductPageQuery extends AbstractPageQuery<SysProduct> {

    @Schema(description = "上级代码")
    private String parentCode;

    @Schema(description = "产品代码")
    private String productCode;

    @Schema(description = "产品名称")
    private String productName;

    @Schema(description = "产品级别")
    private Integer productLevel;

    @Override
    public LambdaQueryWrapper<SysProduct> addLambdaQueryCondition() {
        LambdaQueryWrapper<SysProduct> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.eq(StrUtil.isNotBlank(parentCode), SysProduct::getParentCode, StrUtil.trim(parentCode));
        queryWrapper.eq(StrUtil.isNotBlank(productCode), SysProduct::getProductCode, StrUtil.trim(productCode));
        queryWrapper.like(StrUtil.isNotBlank(productName), SysProduct::getProductName, StrUtil.trim(productName));
        queryWrapper.eq(ObjUtil.isNotNull(productLevel), SysProduct::getProductLevel, productLevel);

        queryWrapper.orderByAsc(SysProduct::getSortNum).orderByAsc(SysProduct::getProductCode);

        return queryWrapper;
    }
}
