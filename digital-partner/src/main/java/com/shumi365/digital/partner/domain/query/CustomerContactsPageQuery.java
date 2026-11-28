package com.shumi365.digital.partner.domain.query;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import com.shumi365.digital.partner.domain.entity.CustomerContacts;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "客户联系人分页查询")
@Data
public class CustomerContactsPageQuery extends AbstractPageQuery<CustomerContacts> {

    @Schema(description = "客户Id")
    private Long customerId;

    @Schema(description = "联系人")
    private String contact;

    @Schema(description = "手机号")
    private String mobile;

    @Schema(description = "邮箱")
    private String email;

    @Override
    public LambdaQueryWrapper<CustomerContacts> addLambdaQueryCondition() {
        LambdaQueryWrapper<CustomerContacts> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.eq(ObjUtil.isNotNull(customerId), CustomerContacts::getCustomerId, customerId);
        queryWrapper.like(StrUtil.isNotBlank(contact), CustomerContacts::getContact, StrUtil.trim(contact));
        queryWrapper.eq(StrUtil.isNotBlank(mobile), CustomerContacts::getMobile, StrUtil.trim(mobile));
        queryWrapper.eq(StrUtil.isNotBlank(email), CustomerContacts::getEmail, StrUtil.trim(email));

        queryWrapper.orderByDesc(CustomerContacts::getCreateTime);

        return queryWrapper;
    }
}
