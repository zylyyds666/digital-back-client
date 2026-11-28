package com.shumi365.digital.biz.sms.register.domain.query;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.biz.sms.register.domain.entity.SmsRegisterCustomTemplate;
import com.shumi365.digital.biz.sms.register.domain.entity.SmsRegisterSupplierTemplate;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "运营商模板分页查询")
@Data
public class SmsRegisterSupplierTemplatePageQuery extends AbstractPageQuery<SmsRegisterSupplierTemplate> {

    @Schema(description = "通道编号")
    private String gateway;

    @Schema(description = "模板编码")
    private String templateCode;

    @Schema(description = "模板名称")
    private String templateName;

    @Schema(description = "模板内容")
    private String templateContent;

    @Schema(description = "签名名称")
    private String signName;

    @Schema(description = "模板类型：1-验证码 2-通知短信 3-推广短信")
    private String bizType;

    @Schema(description = "变量模板：0-否 1-是")
    private Integer variableFlag;

    @Schema(description = "移动运营商报备结果：0-未报备 1-报备中 2-报备成功 3-报备失败 5-报备失效")
    private String operatorCmStatus;

    @Schema(description = "联通运营商报备结果：0-未报备 1-报备中 2-报备成功 3-报备失败 5-报备失效")
    private String operatorCuStatus;

    @Schema(description = "电信运营商报备结果：0-未报备 1-报备中 2-报备成功 3-报备失败 5-报备失效")
    private String operatorCtStatus;

    @Schema(description = "审核状态：0-待审核 1-通过 2-驳回")
    private Integer checkStatus;

    @Override
    public LambdaQueryWrapper<SmsRegisterSupplierTemplate> addLambdaQueryCondition() {
        LambdaQueryWrapper<SmsRegisterSupplierTemplate> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(StrUtil.isNotBlank(gateway), SmsRegisterSupplierTemplate::getGateway, StrUtil.trim(gateway));

        queryWrapper.eq(StrUtil.isNotBlank(templateCode), SmsRegisterSupplierTemplate::getTemplateCode, StrUtil.trim(templateCode));
        queryWrapper.like(StrUtil.isNotBlank((templateName)), SmsRegisterSupplierTemplate::getTemplateCode, StrUtil.trim(templateName));
        queryWrapper.like(StrUtil.isNotBlank((templateContent)), SmsRegisterSupplierTemplate::getTemplateCode, StrUtil.trim(templateContent));
        queryWrapper.eq(StrUtil.isNotBlank(signName), SmsRegisterSupplierTemplate::getSignName, StrUtil.trim(signName));
        queryWrapper.eq(StrUtil.isNotBlank(bizType), SmsRegisterSupplierTemplate::getBizType, StrUtil.trim(bizType));
        queryWrapper.eq(ObjUtil.isNotNull(variableFlag), SmsRegisterSupplierTemplate::getVariableFlag, variableFlag);

        queryWrapper.eq(StrUtil.isNotBlank(operatorCmStatus), SmsRegisterSupplierTemplate::getOperatorCmStatus, StrUtil.trim(operatorCmStatus));
        queryWrapper.eq(StrUtil.isNotBlank(operatorCuStatus), SmsRegisterSupplierTemplate::getOperatorCuStatus, StrUtil.trim(operatorCuStatus));
        queryWrapper.eq(StrUtil.isNotBlank(operatorCtStatus), SmsRegisterSupplierTemplate::getOperatorCtStatus, StrUtil.trim(operatorCtStatus));
        queryWrapper.eq(ObjUtil.isNotNull(checkStatus), SmsRegisterSupplierTemplate::getCheckStatus, checkStatus);

        queryWrapper.ge(ObjUtil.isNotNull(getQueryStartDate()), SmsRegisterSupplierTemplate::getCreateTime, getQueryStartDate());
        queryWrapper.le(ObjUtil.isNotNull(getQueryEndDate()), SmsRegisterSupplierTemplate::getCreateTime, getQueryEndDate());

        queryWrapper.orderByDesc(SmsRegisterSupplierTemplate::getCreateTime);

        return queryWrapper;
    }
}
