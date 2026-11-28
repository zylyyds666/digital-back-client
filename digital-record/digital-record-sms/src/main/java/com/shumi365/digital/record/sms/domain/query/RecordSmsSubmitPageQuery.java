package com.shumi365.digital.record.sms.domain.query;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import com.shumi365.digital.record.sms.domain.entity.RecordSmsSubmit;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "文本短信提交记录分页查询")
@Data
public class RecordSmsSubmitPageQuery extends AbstractPageQuery<RecordSmsSubmit> {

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
    private Integer operator;

    @Schema(description = "省份代码")
    private String provinceCode;

    @Schema(description = "城市代码")
    private String cityCode;

    @Schema(description = "返回状态：0-成功 1-失败 2-未知")
    private Integer returnFlag;

    @Schema(description = "返回状态码")
    private String returnStatus;

    @Override
    public LambdaQueryWrapper<RecordSmsSubmit> addLambdaQueryCondition() {
        LambdaQueryWrapper<RecordSmsSubmit> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.eq(StrUtil.isNotBlank(productCode), RecordSmsSubmit::getProductCode, StrUtil.trim(productCode));
        queryWrapper.eq(ObjUtil.isNotNull(customerId), RecordSmsSubmit::getCustomerId, customerId);
        queryWrapper.eq(StrUtil.isNotBlank(account), RecordSmsSubmit::getAccount, StrUtil.trim(account));
        queryWrapper.eq(StrUtil.isNotBlank(protocolType), RecordSmsSubmit::getProtocolType, StrUtil.trim(protocolType));
        queryWrapper.eq(StrUtil.isNotBlank(businessType), RecordSmsSubmit::getBusinessType, StrUtil.trim(businessType));
        queryWrapper.eq(StrUtil.isNotBlank(messageId), RecordSmsSubmit::getMessageId, StrUtil.trim(messageId));
        queryWrapper.eq(StrUtil.isNotBlank(batchId), RecordSmsSubmit::getBatchId, StrUtil.trim(batchId));
        queryWrapper.eq(StrUtil.isNotBlank(userRequestId), RecordSmsSubmit::getUserRequestId, StrUtil.trim(userRequestId));
        queryWrapper.eq(StrUtil.isNotBlank(templateCode), RecordSmsSubmit::getTemplateCode, StrUtil.trim(templateCode));
        queryWrapper.eq(StrUtil.isNotBlank(serviceCode), RecordSmsSubmit::getServiceCode, StrUtil.trim(serviceCode));
        queryWrapper.eq(StrUtil.isNotBlank(signName), RecordSmsSubmit::getSignName, StrUtil.trim(signName));
        queryWrapper.like(StrUtil.isNotBlank(content), RecordSmsSubmit::getContent, StrUtil.trim(content));
        queryWrapper.eq(ObjUtil.isNotNull(captchaFlag), RecordSmsSubmit::getCaptchaFlag, captchaFlag);
        queryWrapper.eq(StrUtil.isNotBlank(mobile), RecordSmsSubmit::getMobile, StrUtil.trim(mobile));
        queryWrapper.eq(ObjUtil.isNotNull(operator), RecordSmsSubmit::getOperator, operator);
        queryWrapper.eq(StrUtil.isNotBlank(provinceCode), RecordSmsSubmit::getProvinceCode, StrUtil.trim(provinceCode));
        queryWrapper.eq(StrUtil.isNotBlank(cityCode), RecordSmsSubmit::getCityCode, StrUtil.trim(cityCode));
        queryWrapper.eq(ObjUtil.isNotNull(returnFlag), RecordSmsSubmit::getReturnFlag, returnFlag);
        queryWrapper.eq(StrUtil.isNotBlank(returnStatus), RecordSmsSubmit::getReturnStatus, StrUtil.trim(returnStatus));
        if (ObjUtil.isNotNull(getQueryStartDate())) {
            queryWrapper.apply("DATE(submit_time) = DATE({0})", getQueryStartDate());
        }
        queryWrapper.orderByDesc(RecordSmsSubmit::getSubmitTime);

        return queryWrapper;
    }
}
