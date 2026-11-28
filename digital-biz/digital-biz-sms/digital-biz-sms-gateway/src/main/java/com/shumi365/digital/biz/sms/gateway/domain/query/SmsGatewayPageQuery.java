package com.shumi365.digital.biz.sms.gateway.domain.query;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import com.shumi365.digital.biz.sms.gateway.domain.entity.SmsGateway;
import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "通道分页查询")
@Data
public class SmsGatewayPageQuery extends AbstractPageQuery<SmsGateway> {

    @Schema(description = "供应商ID")
    private Long supplierId;

    @Schema(description = "通道编号")
    private String gateway;

    @Schema(description = "通道名称")
    private String gatewayName;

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

    @Override
    public LambdaQueryWrapper<SmsGateway> addLambdaQueryCondition() {
        LambdaQueryWrapper<SmsGateway> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.eq(ObjUtil.isNotNull(supplierId), SmsGateway::getSupplierId, supplierId);
        queryWrapper.eq(StrUtil.isNotBlank(gateway), SmsGateway::getGateway, StrUtil.trim(gateway));
        queryWrapper.like(StrUtil.isNotBlank(gatewayName), SmsGateway::getGatewayName, StrUtil.trim(gatewayName));
        queryWrapper.eq(StrUtil.isNotBlank(productCode), SmsGateway::getProductCode, StrUtil.trim(productCode));
        queryWrapper.eq(StrUtil.isNotBlank(businessType), SmsGateway::getBusinessType, StrUtil.trim(businessType));
        queryWrapper.eq(StrUtil.isNotBlank(protocolType), SmsGateway::getProtocolType, StrUtil.trim(protocolType));
        queryWrapper.eq(ObjUtil.isNotNull(status), SmsGateway::getStatus, status);

        queryWrapper.apply(ObjUtil.isNotNull(statusCm), "gateway in (select gateway from sms_gateway_operator where del_flag=0 and status_cm={0})", statusCm);
        queryWrapper.apply(ObjUtil.isNotNull(statusCu), "gateway in (select gateway from sms_gateway_operator where del_flag=0 and status_cu={0})", statusCu);
        queryWrapper.apply(ObjUtil.isNotNull(statusCt), "gateway in (select gateway from sms_gateway_operator where del_flag=0 and status_ct={0})", statusCt);

        queryWrapper.orderByDesc(SmsGateway::getGateway);

        return queryWrapper;
    }
}
