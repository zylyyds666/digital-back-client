package com.shumi365.digital.record.sms.domain.query;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import com.shumi365.digital.record.sms.domain.entity.RecordSmsReturnMo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "文本短信返回上行记录分页查询")
@Data
public class RecordSmsReturnMoPageQuery extends AbstractPageQuery<RecordSmsReturnMo> {

    @Schema(description = "产品代码")
    private String productCode;

    @Schema(description = "供应商ID")
    private Long supplierId;

    @Schema(description = "通道编号")
    private String gateway;

    @Schema(description = "服务代码")
    private String serviceCode;

    @Schema(description = "内容")
    private String content;

    @Schema(description = "手机号")
    private String mobile;

    @Schema(description = "运营商：1-移动 2-联通 3-电信")
    private Integer operator;

    @Schema(description = "省份代码")
    private String provinceCode;

    @Schema(description = "城市代码")
    private String cityCode;

    @Schema(description = "客户账号")
    private String account;

    @Schema(description = "客户Id")
    private Long customerId;

    @Schema(description = "签名")
    private String signName;

    @Schema(description = "模板编号")
    private String templateCode;

    @Schema(description = "码号")
    private String destNumber;

    @Override
    public LambdaQueryWrapper<RecordSmsReturnMo> addLambdaQueryCondition() {
        LambdaQueryWrapper<RecordSmsReturnMo> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.eq(StrUtil.isNotBlank(productCode), RecordSmsReturnMo::getProductCode, StrUtil.trim(productCode));
        queryWrapper.eq(ObjUtil.isNotNull(supplierId), RecordSmsReturnMo::getSupplierId, supplierId);
        queryWrapper.eq(StrUtil.isNotBlank(gateway), RecordSmsReturnMo::getGateway, StrUtil.trim(gateway));
        queryWrapper.eq(StrUtil.isNotBlank(serviceCode), RecordSmsReturnMo::getServiceCode, StrUtil.trim(serviceCode));
        queryWrapper.like(StrUtil.isNotBlank(content), RecordSmsReturnMo::getContent, StrUtil.trim(content));
        queryWrapper.eq(StrUtil.isNotBlank(mobile), RecordSmsReturnMo::getMobile, StrUtil.trim(mobile));
        queryWrapper.eq(ObjUtil.isNotNull(operator), RecordSmsReturnMo::getOperator, operator);
        queryWrapper.eq(StrUtil.isNotBlank(provinceCode), RecordSmsReturnMo::getProvinceCode, StrUtil.trim(provinceCode));
        queryWrapper.eq(StrUtil.isNotBlank(cityCode), RecordSmsReturnMo::getCityCode, StrUtil.trim(cityCode));

        queryWrapper.eq(ObjUtil.isNotNull(customerId), RecordSmsReturnMo::getCustomerId, customerId);
        queryWrapper.eq(StrUtil.isNotBlank(account), RecordSmsReturnMo::getAccount, StrUtil.trim(account));
        queryWrapper.eq(StrUtil.isNotBlank(signName), RecordSmsReturnMo::getSignName, StrUtil.trim(signName));
        queryWrapper.eq(StrUtil.isNotBlank(templateCode), RecordSmsReturnMo::getTemplateCode, StrUtil.trim(templateCode));
        queryWrapper.eq(StrUtil.isNotBlank(destNumber), RecordSmsReturnMo::getDestNumber, StrUtil.trim(destNumber));
        if (ObjUtil.isNotNull(getQueryStartDate())) {
            queryWrapper.apply("DATE(return_time) = DATE({0})", getQueryStartDate());
        }

        queryWrapper.orderByDesc(RecordSmsReturnMo::getReturnTime);

        return queryWrapper;
    }
}
