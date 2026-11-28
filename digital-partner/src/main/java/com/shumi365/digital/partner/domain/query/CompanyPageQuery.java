package com.shumi365.digital.partner.domain.query;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import com.shumi365.digital.partner.domain.entity.Company;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "公司分页查询")
@Data
public class CompanyPageQuery extends AbstractPageQuery<Company> {

    @Schema(description = "公司名称")
    private String companyName;

    @Schema(description = "统一社会信用代码")
    private String unifiedSocialCreditCode;

    @Schema(description = "联系人")
    private String contact;

    @Schema(description = "联系电话")
    private String telephone;

    @Schema(description = "地址")
    private String address;

    @Override
    public LambdaQueryWrapper<Company> addLambdaQueryCondition() {
        LambdaQueryWrapper<Company> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.like(StrUtil.isNotBlank(companyName), Company::getCompanyName, StrUtil.trim(companyName));
        queryWrapper.eq(StrUtil.isNotBlank(unifiedSocialCreditCode), Company::getUnifiedSocialCreditCode, StrUtil.trim(unifiedSocialCreditCode));
        queryWrapper.like(StrUtil.isNotBlank(contact), Company::getContact, StrUtil.trim(contact));
        queryWrapper.eq(StrUtil.isNotBlank(telephone), Company::getTelephone, StrUtil.trim(telephone));
        queryWrapper.like(StrUtil.isNotBlank(address), Company::getAddress, StrUtil.trim(address));

        queryWrapper.orderByDesc(Company::getCreateTime);

        return queryWrapper;
    }
}
