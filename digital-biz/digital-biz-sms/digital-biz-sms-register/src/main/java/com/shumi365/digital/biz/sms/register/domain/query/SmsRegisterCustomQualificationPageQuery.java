package com.shumi365.digital.biz.sms.register.domain.query;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.biz.sms.register.domain.entity.SmsRegisterCustomQualification;
import com.shumi365.digital.core.common.domain.query.AbstractPageQuery;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Schema(description = "客户资质分页查询")
@Data
public class SmsRegisterCustomQualificationPageQuery extends AbstractPageQuery<SmsRegisterCustomQualification> {

    @Schema(description = "客户Id")
    private Long customerId;

    @Schema(description = "资质用途：useBySelf-自用、useByOther-他用")
    private String qualificationUse;

    @Schema(description = "组织类型：1-企业 2-政府机关或事业单位")
    private String enterpriseType;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "企业名称")
    private String companyName;

    @Schema(description = "企业证件类型：1-企业营业执照 2-组织机构代码证书 3-事业单位法人登记证书 4-社会团体法人登记证书 5-民办非企业登记证书 6-社会信用代码证书 7-三证合一 8-其他")
    private String documentType;

    @Schema(description = "证件号码")
    private String documentCard;

    
    @Schema(description = "法人姓名")
    private String corporateName;

    @Schema(description = "法人证件类型：1-身份证 2-护照 3-港澳居民来往内地通行证 4-台湾居民来往内地通行证 5-港澳台居民居住证 9-其他证件类型")
    private String corporateIdCardType;

    @Schema(description = "法人证件号码")
    private String corporateIdCard;

    @Schema(description = "管理员姓名")
    private String adminName;

    @Schema(description = "管理员证件类型：1-身份证；根据运营商签名实名报备规则，管理员仅支持身份证，否则无法报备成功")
    private String adminIdCardType;

    @Schema(description = "管理员证件号码")
    private String adminIdCard;

    @Schema(description = "管理员手机号")
    private String adminPhone;

    @Override
    public LambdaQueryWrapper<SmsRegisterCustomQualification> addLambdaQueryCondition() {
        LambdaQueryWrapper<SmsRegisterCustomQualification> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.eq(ObjUtil.isNotNull(customerId), SmsRegisterCustomQualification::getCustomerId, customerId);
        queryWrapper.eq(StrUtil.isNotBlank(qualificationUse), SmsRegisterCustomQualification::getQualificationUse, StrUtil.trim(qualificationUse));
        queryWrapper.eq(StrUtil.isNotBlank(enterpriseType), SmsRegisterCustomQualification::getEnterpriseType, StrUtil.trim(enterpriseType));
        queryWrapper.like(StrUtil.isNotBlank(remark), SmsRegisterCustomQualification::getRemark, StrUtil.trim(remark));

        queryWrapper.eq(StrUtil.isNotBlank(companyName), SmsRegisterCustomQualification::getCompanyName, StrUtil.trim(companyName));
        queryWrapper.eq(StrUtil.isNotBlank(documentType), SmsRegisterCustomQualification::getDocumentType, StrUtil.trim(documentType));
        queryWrapper.eq(StrUtil.isNotBlank(documentCard), SmsRegisterCustomQualification::getDocumentCard, StrUtil.trim(documentCard));

        queryWrapper.eq(StrUtil.isNotBlank(corporateName), SmsRegisterCustomQualification::getCorporateName, StrUtil.trim(corporateName));
        queryWrapper.eq(StrUtil.isNotBlank(corporateIdCardType), SmsRegisterCustomQualification::getCorporateIdCardType, StrUtil.trim(corporateIdCardType));
        queryWrapper.eq(StrUtil.isNotBlank(corporateIdCard), SmsRegisterCustomQualification::getCorporateIdCard, StrUtil.trim(corporateIdCard));

        queryWrapper.eq(StrUtil.isNotBlank(adminName), SmsRegisterCustomQualification::getAdminName, StrUtil.trim(adminName));
        queryWrapper.eq(StrUtil.isNotBlank(adminIdCardType), SmsRegisterCustomQualification::getAdminIdCardType, StrUtil.trim(adminIdCardType));
        queryWrapper.eq(StrUtil.isNotBlank(adminIdCard), SmsRegisterCustomQualification::getAdminIdCard, StrUtil.trim(adminIdCard));
        queryWrapper.eq(StrUtil.isNotBlank(adminPhone), SmsRegisterCustomQualification::getAdminPhone, StrUtil.trim(adminPhone));

        queryWrapper.ge(ObjUtil.isNotNull(getQueryStartDate()), SmsRegisterCustomQualification::getCreateTime, getQueryStartDate());
        queryWrapper.le(ObjUtil.isNotNull(getQueryEndDate()), SmsRegisterCustomQualification::getCreateTime, getQueryEndDate());

        queryWrapper.orderByDesc(SmsRegisterCustomQualification::getCreateTime);

        return queryWrapper;
    }
}
