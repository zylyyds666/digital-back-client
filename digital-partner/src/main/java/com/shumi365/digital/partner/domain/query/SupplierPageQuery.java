package com.shumi365.digital.partner.domain.query;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import com.shumi365.digital.partner.domain.entity.Supplier;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "供应商分页查询")
@Data
public class SupplierPageQuery extends AbstractPageQuery<Supplier> {

    @Schema(description = "供应商Id")
    private Long supplierId;

    @Schema(description = "供应商名称")
    private String supplierName;

    @Schema(description = "统一社会信用代码")
    private String unifiedSocialCreditCode;

    @Schema(description = "行业分类")
    private String industry;

    @Schema(description = "状态：0-未审核 1-通过 2-禁用")
    private Integer status;

    @Schema(description = "审核状态：0-未审核 1-已审核 2-已驳回")
    private Integer checkStatus;


    @Override
    public LambdaQueryWrapper<Supplier> addLambdaQueryCondition() {
        LambdaQueryWrapper<Supplier> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.eq(ObjUtil.isNotNull(supplierId), Supplier::getId, supplierId);
        queryWrapper.like(StrUtil.isNotBlank(supplierName), Supplier::getSupplierName, StrUtil.trim(supplierName));
        queryWrapper.eq(StrUtil.isNotBlank(unifiedSocialCreditCode), Supplier::getUnifiedSocialCreditCode, StrUtil.trim(unifiedSocialCreditCode));
        queryWrapper.eq(StrUtil.isNotBlank(industry), Supplier::getIndustry, StrUtil.trim(industry));

        queryWrapper.eq(ObjUtil.isNotNull(status), Supplier::getStatus, status);
        queryWrapper.eq(ObjUtil.isNotNull(checkStatus), Supplier::getCheckStatus, checkStatus);

        queryWrapper.orderByDesc(Supplier::getCreateTime);

        return queryWrapper;
    }
}
