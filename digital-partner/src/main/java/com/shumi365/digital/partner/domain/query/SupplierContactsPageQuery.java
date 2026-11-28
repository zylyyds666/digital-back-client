package com.shumi365.digital.partner.domain.query;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import com.shumi365.digital.partner.domain.entity.SupplierContacts;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "供应商联系人分页查询")
@Data
public class SupplierContactsPageQuery extends AbstractPageQuery<SupplierContacts> {

    @Schema(description = "供应商Id")
    private Long supplierId;

    @Schema(description = "联系人")
    private String contact;

    @Schema(description = "手机号")
    private String mobile;

    @Schema(description = "邮箱")
    private String email;

    @Override
    public LambdaQueryWrapper<SupplierContacts> addLambdaQueryCondition() {
        LambdaQueryWrapper<SupplierContacts> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.eq(ObjUtil.isNotNull(supplierId), SupplierContacts::getSupplierId, supplierId);
        queryWrapper.like(StrUtil.isNotBlank(contact), SupplierContacts::getContact, StrUtil.trim(contact));
        queryWrapper.eq(StrUtil.isNotBlank(mobile), SupplierContacts::getMobile, StrUtil.trim(mobile));
        queryWrapper.eq(StrUtil.isNotBlank(email), SupplierContacts::getEmail, StrUtil.trim(email));

        queryWrapper.orderByDesc(SupplierContacts::getCreateTime);

        return queryWrapper;
    }
}
