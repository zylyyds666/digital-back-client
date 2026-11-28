package com.shumi365.digital.partner.domain.query;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import com.shumi365.digital.partner.domain.entity.Customer;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "客户分页查询")
@Data
public class CustomerPageQuery extends AbstractPageQuery<Customer> {

    @Schema(description = "客户Id")
    private Long customerId;

    @Schema(description = "客户名称")
    private String customerName;

    @Schema(description = "统一社会信用代码")
    private String unifiedSocialCreditCode;

    @Schema(description = "行业分类")
    private String industry;

    @Schema(description = "状态：0-未审核 1-通过 2-禁用")
    private Integer status;

    @Schema(description = "审核状态：0-未审核 1-已审核 2-已驳回")
    private Integer checkStatus;


    @Override
    public LambdaQueryWrapper<Customer> addLambdaQueryCondition() {
        LambdaQueryWrapper<Customer> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.eq(ObjUtil.isNotNull(customerId), Customer::getId, customerId);
        queryWrapper.like(StrUtil.isNotBlank(customerName), Customer::getCustomerName, StrUtil.trim(customerName));
        queryWrapper.eq(StrUtil.isNotBlank(unifiedSocialCreditCode), Customer::getUnifiedSocialCreditCode, StrUtil.trim(unifiedSocialCreditCode));
        queryWrapper.eq(StrUtil.isNotBlank(industry), Customer::getIndustry, StrUtil.trim(industry));

        queryWrapper.eq(ObjUtil.isNotNull(status), Customer::getStatus, status);
        queryWrapper.eq(ObjUtil.isNotNull(checkStatus), Customer::getCheckStatus, checkStatus);

        queryWrapper.orderByDesc(Customer::getCreateTime);

        return queryWrapper;
    }
}
