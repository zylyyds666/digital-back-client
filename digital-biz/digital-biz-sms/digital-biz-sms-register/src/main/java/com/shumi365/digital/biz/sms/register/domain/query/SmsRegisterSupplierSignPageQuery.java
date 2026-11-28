package com.shumi365.digital.biz.sms.register.domain.query;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.biz.sms.register.domain.entity.SmsRegisterSupplierSign;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "运营商签名分页查询")
@Data
public class SmsRegisterSupplierSignPageQuery extends AbstractPageQuery<SmsRegisterSupplierSign> {

    @Schema(description = "通道编号")
    private String gateway;

    @Schema(description = "客户账号")
    private String account;

    @Schema(description = "签名名称")
    private String signName;

    @Schema(description = "审核状态：0-待审核 1-通过 2-驳回")
    private Integer checkStatus;

    @Schema(description = "运营商报备移动状态：0-待审核 1-通过 2-驳回")
    private String operatorCmStatus;

    @Schema(description = "运营商报备联通状态：0-待审核 1-通过 2-驳回")
    private String operatorCuStatus;

    @Schema(description = "运营商报备电信状态：0-待审核 1-通过 2-驳回")
    private String operatorCtStatus;

    @Override
    public LambdaQueryWrapper<SmsRegisterSupplierSign> addLambdaQueryCondition() {
        LambdaQueryWrapper<SmsRegisterSupplierSign> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.eq(StrUtil.isNotBlank(gateway), SmsRegisterSupplierSign::getGateway, StrUtil.trim(gateway));
        queryWrapper.eq(StrUtil.isNotBlank(signName), SmsRegisterSupplierSign::getSignName, StrUtil.trim(signName));

        queryWrapper.eq(ObjUtil.isNotNull(checkStatus), SmsRegisterSupplierSign::getCheckStatus, checkStatus);
        queryWrapper.eq(StrUtil.isNotBlank(operatorCmStatus), SmsRegisterSupplierSign::getOperatorCmStatus, StrUtil.trim(operatorCmStatus));
        queryWrapper.eq(StrUtil.isNotBlank(operatorCuStatus), SmsRegisterSupplierSign::getOperatorCuStatus, StrUtil.trim(operatorCuStatus));
        queryWrapper.eq(StrUtil.isNotBlank(operatorCtStatus), SmsRegisterSupplierSign::getOperatorCtStatus, StrUtil.trim(operatorCtStatus));

        queryWrapper.ge(ObjUtil.isNotNull(getQueryStartDate()), SmsRegisterSupplierSign::getCreateTime, getQueryStartDate());
        queryWrapper.le(ObjUtil.isNotNull(getQueryEndDate()), SmsRegisterSupplierSign::getCreateTime, getQueryEndDate());

        queryWrapper.orderByDesc(SmsRegisterSupplierSign::getCreateTime);

        return queryWrapper;
    }
}
