package com.shumi365.digital.biz.sms.account.domain.query;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import com.shumi365.digital.biz.sms.account.domain.entity.SmsAccount;
import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "接口账号分页查询")
@Data
public class SmsAccountPageQuery extends AbstractPageQuery<SmsAccount> {

    @Schema(description = "客户Id")
    private Long customerId;

    @Schema(description = "客户账号")
    private String account;

    @Schema(description = "账号名称")
    private String accountName;

    @Schema(description = "产品代码")
    @Hidden
    private String productCode;

    @Schema(description = "业务类型：字典business_ype")
    private String businessType;

    @Schema(description = "协议类型：")
    private String protocolType;

    @Schema(description = "状态：0-启用 1-禁用")
    private Integer status;

    @Schema(description = "移动状态：0-启用 1-禁用")
    private Integer statusCm;

    @Schema(description = "联通状态：0-启用 1-禁用")
    private Integer statusCu;

    @Schema(description = "电信状态：0-启用 1-禁用")
    private Integer statusCt;

    @Schema(description = "签名类型：0-自定义 1-匹配签名 2-签名扩展对应 3-服务端设置签名扩展")
    private Integer signType;

    @Schema(description = "路由id")
    private Long routerId;

    @Override
    public LambdaQueryWrapper<SmsAccount> addLambdaQueryCondition() {
        LambdaQueryWrapper<SmsAccount> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.eq(ObjUtil.isNotNull(customerId), SmsAccount::getCustomerId, customerId);
        queryWrapper.eq(ObjUtil.isNotNull(routerId), SmsAccount::getRouterId, routerId);
        queryWrapper.eq(StrUtil.isNotBlank(account), SmsAccount::getAccount, StrUtil.trim(account));
        queryWrapper.like(StrUtil.isNotBlank(accountName), SmsAccount::getAccountName, StrUtil.trim(accountName));
        queryWrapper.eq(StrUtil.isNotBlank(productCode), SmsAccount::getProductCode, StrUtil.trim(productCode));
        queryWrapper.eq(StrUtil.isNotBlank(businessType), SmsAccount::getBusinessType, StrUtil.trim(businessType));
        queryWrapper.eq(StrUtil.isNotBlank(protocolType), SmsAccount::getProtocolType, StrUtil.trim(protocolType));
        queryWrapper.eq(ObjUtil.isNotNull(status), SmsAccount::getStatus, status);

        queryWrapper.ge(ObjUtil.isNotNull(getQueryStartDate()), SmsAccount::getCreateTime, getQueryStartDate());
        queryWrapper.le(ObjUtil.isNotNull(getQueryEndDate()), SmsAccount::getCreateTime, getQueryEndDate());

        queryWrapper.apply(ObjUtil.isNotNull(statusCm), "account in (select account from sms_account_operator where del_flag=0 and status_cm={0})", statusCm);
        queryWrapper.apply(ObjUtil.isNotNull(statusCu), "account in (select account from sms_account_operator where del_flag=0 and status_cu={0})", statusCu);
        queryWrapper.apply(ObjUtil.isNotNull(statusCt), "account in (select account from sms_account_operator where del_flag=0 and status_ct={0})", statusCt);

        queryWrapper.apply(ObjUtil.isNotNull(signType), "account in (select account from sms_account_config where del_flag=0 and sign_type={0})", signType);

        queryWrapper.orderByDesc(SmsAccount::getAccount);

        return queryWrapper;
    }
}
