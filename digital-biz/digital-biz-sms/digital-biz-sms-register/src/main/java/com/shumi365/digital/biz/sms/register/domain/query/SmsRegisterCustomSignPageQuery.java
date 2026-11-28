package com.shumi365.digital.biz.sms.register.domain.query;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.biz.sms.register.domain.entity.SmsRegisterCustomSign;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "客户签名分页查询")
@Data
public class SmsRegisterCustomSignPageQuery extends AbstractPageQuery<SmsRegisterCustomSign> {

    @Schema(description = "客户Id")
    private Long customerId;

    @Schema(description = "客户账号")
    private String account;

    @Schema(description = "审核状态：0-待审核 1-通过 2-驳回")
    private Integer checkStatus;

    @Schema(description = "签名名称")
    private String signName;

    @Schema(description = "签名编码")
    private String signCode;

    @Schema(description = "适用场景：0-通用 1-验证码 2-通知短信 3-推广短信")
    private String scene;

    @Schema(description = "签名用途：useBySelf-自用、useByOther-他用")
    private String thirdParty;

    @Schema(description = "资质ID")
    private Long qualificationId;

    @Schema(description = "签名来源：1-企事业单位 2-已上线APP 3-已注册商标名")
    private String signSource;

    @Schema(description = "场景说明")
    private String remark;

    @Schema(description = "移动运营商报备结果：0-未报备 1-报备中 2-报备成功 3-报备失败 5-报备失效")
    private String operatorCmStatus;

    @Schema(description = "联通运营商报备结果：0-未报备 1-报备中 2-报备成功 3-报备失败 5-报备失效")
    private String operatorCuStatus;

    @Schema(description = "电信运营商报备结果：0-未报备 1-报备中 2-报备成功 3-报备失败 5-报备失效")
    private String operatorCtStatus;

    @Override
    public LambdaQueryWrapper<SmsRegisterCustomSign> addLambdaQueryCondition() {
        LambdaQueryWrapper<SmsRegisterCustomSign> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.eq(ObjUtil.isNotNull(customerId), SmsRegisterCustomSign::getCustomerId, customerId);
        queryWrapper.eq(StrUtil.isNotBlank(account), SmsRegisterCustomSign::getAccount, StrUtil.trim(account));
        queryWrapper.eq(StrUtil.isNotBlank(signName), SmsRegisterCustomSign::getSignName, StrUtil.trim(signName));
        queryWrapper.eq(StrUtil.isNotBlank(signCode), SmsRegisterCustomSign::getSignCode, StrUtil.trim(signCode));
        queryWrapper.eq(StrUtil.isNotBlank(scene), SmsRegisterCustomSign::getScene, StrUtil.trim(scene));
        queryWrapper.eq(StrUtil.isNotBlank(thirdParty), SmsRegisterCustomSign::getThirdParty, StrUtil.trim(thirdParty));
        queryWrapper.eq(ObjUtil.isNotNull(qualificationId), SmsRegisterCustomSign::getQualificationId, qualificationId);
        queryWrapper.eq(StrUtil.isNotBlank(signSource), SmsRegisterCustomSign::getSignSource, StrUtil.trim(signSource));
        queryWrapper.like(StrUtil.isNotBlank(remark), SmsRegisterCustomSign::getRemark, StrUtil.trim(remark));

        queryWrapper.eq(StrUtil.isNotBlank(operatorCmStatus), SmsRegisterCustomSign::getOperatorCmStatus, StrUtil.trim(operatorCmStatus));
        queryWrapper.eq(StrUtil.isNotBlank(operatorCuStatus), SmsRegisterCustomSign::getOperatorCuStatus, StrUtil.trim(operatorCuStatus));
        queryWrapper.eq(StrUtil.isNotBlank(operatorCtStatus), SmsRegisterCustomSign::getOperatorCtStatus, StrUtil.trim(operatorCtStatus));
        queryWrapper.eq(ObjUtil.isNotNull(checkStatus), SmsRegisterCustomSign::getCheckStatus, checkStatus);

        queryWrapper.ge(ObjUtil.isNotNull(getQueryStartDate()), SmsRegisterCustomSign::getCreateTime, getQueryStartDate());
        queryWrapper.le(ObjUtil.isNotNull(getQueryEndDate()), SmsRegisterCustomSign::getCreateTime, getQueryEndDate());

        queryWrapper.orderByDesc(SmsRegisterCustomSign::getCreateTime);

        return queryWrapper;
    }
}
