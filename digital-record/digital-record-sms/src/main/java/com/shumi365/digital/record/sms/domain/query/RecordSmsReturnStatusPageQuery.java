package com.shumi365.digital.record.sms.domain.query;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import com.shumi365.digital.record.sms.domain.entity.RecordSmsReturnStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Schema(description = "文本短信返回状态记录分页查询")
@Data
public class RecordSmsReturnStatusPageQuery extends AbstractPageQuery<RecordSmsReturnStatus> {

    @Schema(description = "产品代码")
    private String productCode;

    @Schema(description = "供应商ID")
    private Long supplierId;

    @Schema(description = "通道编号")
    private String gateway;

    @Schema(description = "通道批次ID")
    private String gatewayBatchId;

    @Schema(description = "服务代码")
    private String serviceCode;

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

    @Schema(description = "返回时间")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date returnTime;

    @Override
    public LambdaQueryWrapper<RecordSmsReturnStatus> addLambdaQueryCondition() {
        LambdaQueryWrapper<RecordSmsReturnStatus> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.eq(StrUtil.isNotBlank(productCode), RecordSmsReturnStatus::getProductCode, StrUtil.trim(productCode));
        queryWrapper.eq(ObjUtil.isNotNull(supplierId), RecordSmsReturnStatus::getSupplierId, supplierId);
        queryWrapper.eq(StrUtil.isNotBlank(gateway), RecordSmsReturnStatus::getGateway, StrUtil.trim(gateway));
        queryWrapper.eq(StrUtil.isNotBlank(gatewayBatchId), RecordSmsReturnStatus::getGatewayBatchId, StrUtil.trim(gatewayBatchId));
        queryWrapper.eq(StrUtil.isNotBlank(serviceCode), RecordSmsReturnStatus::getServiceCode, StrUtil.trim(serviceCode));
        queryWrapper.eq(StrUtil.isNotBlank(mobile), RecordSmsReturnStatus::getMobile, StrUtil.trim(mobile));
        queryWrapper.eq(ObjUtil.isNotNull(operator), RecordSmsReturnStatus::getOperator, operator);
        queryWrapper.eq(StrUtil.isNotBlank(provinceCode), RecordSmsReturnStatus::getProvinceCode, StrUtil.trim(provinceCode));
        queryWrapper.eq(StrUtil.isNotBlank(cityCode), RecordSmsReturnStatus::getCityCode, StrUtil.trim(cityCode));
        queryWrapper.eq(ObjUtil.isNotNull(returnFlag), RecordSmsReturnStatus::getReturnFlag, returnFlag);
        queryWrapper.eq(StrUtil.isNotBlank(returnStatus), RecordSmsReturnStatus::getReturnStatus, StrUtil.trim(returnStatus));

        if (ObjUtil.isNotNull(getQueryStartDate())) {
            queryWrapper.apply("DATE(return_time) = DATE({0})", getQueryStartDate());
        }

//        queryWrapper.ge(ObjUtil.isNotNull(getQueryStartDate()), TextSmsRecordReturnStatus::getReturnTime, getQueryStartDate());
//        queryWrapper.le(ObjUtil.isNotNull(getQueryEndDate()), TextSmsRecordReturnStatus::getReturnTime, getQueryEndDate());

        queryWrapper.orderByDesc(RecordSmsReturnStatus::getReturnTime);

        return queryWrapper;
    }
}
