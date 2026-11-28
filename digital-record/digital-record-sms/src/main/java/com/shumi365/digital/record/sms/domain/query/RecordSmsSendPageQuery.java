package com.shumi365.digital.record.sms.domain.query;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import com.shumi365.digital.record.sms.domain.entity.RecordSmsSend;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "文本短信发送记录分页查询")
@Data
public class RecordSmsSendPageQuery extends AbstractPageQuery<RecordSmsSend> {

    @Schema(description = "产品代码")
    private String productCode;

    @Schema(description = "客户Id")
    private Long customerId;

    @Schema(description = "客户账号")
    private String account;

    @Schema(description = "协议类型：cmpp2.0/http")
    private String protocolType;

    @Schema(description = "业务类型：字典值")
    private String businessType;

    @Schema(description = "消息ID")
    private String messageId;

    @Schema(description = "批次ID")
    private String batchId;

    @Schema(description = "客户自定义ID")
    private String userRequestId;

    @Schema(description = "模板编号")
    private String templateCode;

    @Schema(description = "服务代码")
    private String serviceCode;

    @Schema(description = "签名")
    private String signName;

    @Schema(description = "内容")
    private String content;

    @Schema(description = "验证码标记：0-否 1-是")
    private Integer captchaFlag;

    @Schema(description = "手机号")
    private String mobile;

    @Schema(description = "运营商：1-移动 2-联通 3-电信")
    private String operator;

    @Schema(description = "省份代码")
    private String provinceCode;

    @Schema(description = "城市代码")
    private String cityCode;

    @Schema(description = "供应商ID")
    private Long supplierId;

    @Schema(description = "通道编号")
    private String gateway;

    @Schema(description = "通道模板编号")
    private String gatewayTemplateCode;

    @Schema(description = "通道服务代码")
    private String gatewayServiceCode;

    @Schema(description = "通道批次ID")
    private String gatewayBatchId;

    @Schema(description = "发送状态：0-成功 1-失败")
    private Integer sendStatus;

    @Schema(description = "返回状态：0-成功 1-失败 2-未知")
    private Integer returnFlag;

    @Schema(description = "返回状态码")
    private String returnStatus;


    @Override
    public LambdaQueryWrapper<RecordSmsSend> addLambdaQueryCondition() {
        LambdaQueryWrapper<RecordSmsSend> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.eq(StrUtil.isNotBlank(productCode), RecordSmsSend::getProductCode, StrUtil.trim(productCode));
        queryWrapper.eq(ObjUtil.isNotNull(customerId), RecordSmsSend::getCustomerId, customerId);
        queryWrapper.eq(StrUtil.isNotBlank(account), RecordSmsSend::getAccount, StrUtil.trim(account));
        queryWrapper.eq(StrUtil.isNotBlank(protocolType), RecordSmsSend::getProtocolType, StrUtil.trim(protocolType));
        queryWrapper.eq(StrUtil.isNotBlank(businessType), RecordSmsSend::getBusinessType, StrUtil.trim(businessType));
        queryWrapper.eq(StrUtil.isNotBlank(messageId), RecordSmsSend::getMessageId, StrUtil.trim(messageId));
        queryWrapper.eq(StrUtil.isNotBlank(batchId), RecordSmsSend::getBatchId, StrUtil.trim(batchId));
        queryWrapper.eq(StrUtil.isNotBlank(userRequestId), RecordSmsSend::getUserRequestId, StrUtil.trim(userRequestId));
        queryWrapper.eq(StrUtil.isNotBlank(templateCode), RecordSmsSend::getTemplateCode, StrUtil.trim(templateCode));
        queryWrapper.eq(StrUtil.isNotBlank(serviceCode), RecordSmsSend::getServiceCode, StrUtil.trim(serviceCode));
        queryWrapper.eq(StrUtil.isNotBlank(signName), RecordSmsSend::getSignName, StrUtil.trim(signName));
        queryWrapper.like(StrUtil.isNotBlank(content), RecordSmsSend::getContent, StrUtil.trim(content));
        queryWrapper.eq(ObjUtil.isNotNull(captchaFlag), RecordSmsSend::getCaptchaFlag, captchaFlag);
        queryWrapper.eq(StrUtil.isNotBlank(mobile), RecordSmsSend::getMobile, StrUtil.trim(mobile));
        queryWrapper.eq(ObjUtil.isNotNull(operator), RecordSmsSend::getOperator, operator);
        queryWrapper.eq(StrUtil.isNotBlank(provinceCode), RecordSmsSend::getProvinceCode, StrUtil.trim(provinceCode));
        queryWrapper.eq(StrUtil.isNotBlank(cityCode), RecordSmsSend::getCityCode, StrUtil.trim(cityCode));

        queryWrapper.eq(ObjUtil.isNotNull(supplierId), RecordSmsSend::getSupplierId, supplierId);
        queryWrapper.eq(StrUtil.isNotBlank(gateway), RecordSmsSend::getGateway, StrUtil.trim(gateway));
        queryWrapper.eq(StrUtil.isNotBlank(gatewayTemplateCode), RecordSmsSend::getGatewayTemplateCode, StrUtil.trim(gatewayTemplateCode));
        queryWrapper.eq(StrUtil.isNotBlank(gatewayServiceCode), RecordSmsSend::getGatewayServiceCode, StrUtil.trim(gatewayServiceCode));
        queryWrapper.eq(StrUtil.isNotBlank(gatewayBatchId), RecordSmsSend::getGatewayBatchId, StrUtil.trim(gatewayBatchId));
        queryWrapper.eq(ObjUtil.isNotNull(sendStatus), RecordSmsSend::getSendStatus, sendStatus);

        queryWrapper.eq(ObjUtil.isNotNull(returnFlag), RecordSmsSend::getReturnFlag, returnFlag);
        queryWrapper.eq(StrUtil.isNotBlank(returnStatus), RecordSmsSend::getReturnStatus, StrUtil.trim(returnStatus));
        if (ObjUtil.isNotNull(getQueryStartDate())) {
            queryWrapper.apply("DATE(submit_time) = DATE({0})", getQueryStartDate());
        }
        queryWrapper.orderByDesc(RecordSmsSend::getSendTime);

        return queryWrapper;
    }
}
