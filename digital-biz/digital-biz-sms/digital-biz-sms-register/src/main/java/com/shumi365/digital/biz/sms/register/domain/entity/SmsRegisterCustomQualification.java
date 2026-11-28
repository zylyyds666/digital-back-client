package com.shumi365.digital.biz.sms.register.domain.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.shumi365.digital.core.base.BaseCheckEntity;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;
import java.util.List;

@Schema(description = "客户实名资质表")
@Data
@EqualsAndHashCode(callSuper = false)
@TableName(value="sms_register_custom_qualification")
public class SmsRegisterCustomQualification extends BaseCheckEntity {
    private static final long serialVersionUID = 1L;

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

    @Schema(description = "上传企业证件")
    private String documentUrl;


    @Schema(description = "法人姓名")
    private String corporateName;

    @Schema(description = "法人证件类型：1-身份证 2-护照 3-港澳居民来往内地通行证 4-台湾居民来往内地通行证 5-港澳台居民居住证 9-其他证件类型")
    private String corporateIdCardType;

    @Schema(description = "法人证件号码")
    private String corporateIdCard;

    @Schema(description = "法人证件有效期")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date corporateIdTermBegin;

    @Schema(description = "法人证件有效期：证照有效期为长期时，有效期截止时间可填入：2099年12月31日")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date corporateIdTermEnd;


    @Schema(description = "管理员姓名")
    private String adminName;

    @Schema(description = "管理员证件类型：1-身份证；根据运营商签名实名报备规则，管理员仅支持身份证，否则无法报备成功")
    private String adminIdCardType;

    @Schema(description = "管理员证件号码")
    private String adminIdCard;

    @Schema(description = "管理员证件有效期")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date adminIdTermBegin;

    @Schema(description = "管理员证件有效期：证照有效期为长期时，有效期截止时间可填入：2099年12月31日")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date adminIdTermEnd;

    @Schema(description = "上传管理员证件头像面（人像面）")
    private String adminIdCardFront; // 正面（头像面）

    @Schema(description = "上传管理员证件国徽面（国徽面/背面）")
    private String adminIdCardBack;  // 背面（国徽面）

    @Schema(description = "管理员手机号")
    private String adminPhone;

    /*****翻译字段****/
    @Schema(description = "企业证件类型名称")
    @TableField(exist = false)
    private String documentTypeName;

    @Schema(description = "法人证件类型名称")
    @TableField(exist = false)
    private String corporateIdCardTypeName;

    @Schema(description = "管理员证件类型名称")
    @TableField(exist = false)
    private String adminIdCardTypeName;


    @Schema(description = "更多资料")
    @TableField(exist = false)
    private List<SmsRegisterCustomQualificationAttachment> additionalMaterials;

}
