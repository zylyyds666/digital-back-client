package com.shumi365.digital.biz.sms.register.domain.dto;

import cn.hutool.core.util.IdcardUtil;
import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.utils.ValidateUtil;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;
import java.util.Date;
import java.util.List;

@Schema(description = "文本短信账号资质新增参数")
@Data
public class SmsRegisterCustomQualificationAddDTO {

    @Schema(description = "客户Id")
    private Long customerId;

    @Schema(description = "资质用途：useBySelf-自用、useByOther-他用")
    @NotBlank(message = "资质用途不能为空")
    private String qualificationUse;

    @Schema(description = "组织类型：1-企业 2-政府机关或事业单位")
    @NotBlank(message = "组织类型不能为空")
    private String enterpriseType;

    @Schema(description = "备注")
    @Size(max = 100, message = "备注长度不能超过100字")
    private String remark;


    @Schema(description = "企业名称")
    @NotBlank(message = "企业名称不能为空")
    @Size(max = 30, message = "企业名称长度不能超过30字")
    private String companyName;

    @Schema(description = "企业证件类型：1-企业营业执照 2-组织机构代码证书 3-事业单位法人登记证书 4-社会团体法人登记证书 5-民办非企业登记证书 6-社会信用代码证书 7-三证合一 8-其他")
    @NotBlank(message = "企业证件类型不能为空")
    private String documentType;

    @Schema(description = "证件号码")
    @NotBlank(message = "证件号码不能为空")
    private String documentCard;


    @Schema(description = "法人姓名")
    @NotBlank(message = "法人姓名不能为空")
    @Size(max = 10, message = "法人姓名长度不能超过10字")
    private String corporateName;

    @Schema(description = "法人证件类型：1-身份证 2-护照 3-港澳居民来往内地通行证 4-台湾居民来往内地通行证 5-港澳台居民居住证 9-其他证件类型")
    @NotBlank(message = "法人证件类型不能为空")
    private String corporateIdCardType;

    @Schema(description = "法人证件号码")
    @NotBlank(message = "法人证件号码不能为空")
    private String corporateIdCard;

    @Schema(description = "法人证件有效期")
    @NotNull(message = "法人证件有效期不能为空")
    private Date corporateIdTermBegin;

    @Schema(description = "法人证件有效期：证照有效期为长期时，有效期截止时间可填入：2099年12月31日")
    @NotNull(message = "法人证件有效期不能为空")
    private Date corporateIdTermEnd;


    @Schema(description = "管理员姓名")
    @NotBlank(message = "管理员姓名不能为空")
    @Size(max = 10, message = "管理员姓名长度不能超过10字")
    private String adminName;

    @Schema(description = "管理员证件类型：1-身份证；根据运营商签名实名报备规则，管理员仅支持身份证，否则无法报备成功")
    @NotBlank(message = "管理员证件类型不能为空")
    private String adminIdCardType;

    @Schema(description = "管理员证件号码")
    @NotBlank(message = "管理员证件号码不能为空")
    private String adminIdCard;

    @Schema(description = "管理员证件有效期")
    @NotNull(message = "管理员证件有效期不能为空")
    private Date adminIdTermBegin;

    @Schema(description = "管理员证件有效期：证照有效期为长期时，有效期截止时间可填入：2099年12月31日")
    @NotNull(message = "管理员证件有效期不能为空")
    private Date adminIdTermEnd;

    @Schema(description = "管理员手机号")
    @NotBlank(message = "管理员手机号不能为空")
    @Pattern(regexp = ValidateUtil.regMobile, message = "11位手机号格式不正确")
    private String adminPhone;

    @Schema(description = "上传管理员证件头像面（人像面）")
    @NotBlank(message = "管理员证件头像面（人像面）不能为空")
    private String adminIdCardFront; // 正面（头像面）

    @Schema(description = "上传管理员证件国徽面（国徽面/背面）")
    @NotBlank(message = "管理员证件国徽面（国徽面/背面）不能为空")
    private String adminIdCardBack;  // 背面（国徽面）

    @Schema(description = "上传企业证件")
    @NotBlank(message = "传企业证件不能为空")
    private String documentUrl;

    @Schema(description = "补充文件id")
    @NotNull(message = "补充文件不能为空")
    @Size(max = 6, message = "补充文件最多上传6个")
    List<Long>fileId;
    /**
     * 检测参数
     */
    public void validate() {
        if (ObjUtil.isNull(customerId)) {
            throw new MyException("客户ID不能为空");
        }

        if (StrUtil.isBlank(documentUrl)) {
            throw new MyException("传企业证件不能为空");
        }
        if (StrUtil.isBlank(adminIdCardBack)) {
            throw new MyException("管理员证件国徽面（国徽面/背面）不能为空");
        }
        if (StrUtil.isBlank(adminIdCardFront)) {
            throw new MyException("管理员证件头像面（人像面）不能为空");
        }

        if (StrUtil.isBlank(qualificationUse)) {
            throw new MyException("资质用途不能为空");
        }
        if (StrUtil.isBlank(enterpriseType)) {
            throw new MyException("组织类型不能为空");
        }
        if (StrUtil.isNotBlank(remark)) {
            remark = remark.trim();
            if (remark.length() > 100) {
                throw new MyException("说明长度不能超过100字");
            }
        }
        if (StrUtil.isBlank(companyName)) {
            throw new MyException("企业名称不能为空");
        }
        if (StrUtil.isNotBlank(companyName)) {
            companyName = companyName.trim();
            if (companyName.length() > 30) {
                throw new MyException("企业名称长度不能超过30字");
            }
        }
        if (StrUtil.isBlank(documentType)) {
            throw new MyException("企业证件类型不能为空");
        }
        if (StrUtil.isBlank(documentCard)) {
            throw new MyException("证件号码不能为空");
        }
        if (StrUtil.isBlank(corporateName)) {
            throw new MyException("法人姓名不能为空");
        }
        if (StrUtil.isBlank(corporateIdCardType)) {
            throw new MyException("法人证件类型不能为空");
        }
        if (StrUtil.isBlank(corporateIdCard)) {
            throw new MyException("法人证件号码不能为空");
        }
        if (StrUtil.equals("1",corporateIdCardType)){
            if (!IdcardUtil.isValidCard(corporateIdCard)) {
                throw new MyException("身份证号码格式不正确");
            }
        }
        if (ObjUtil.isNull(corporateIdTermBegin)) {
            throw new MyException("法人证件有效期不能为空");
        }
        if (ObjUtil.isNull(corporateIdTermEnd)) {
            throw new MyException("法人证件有效期不能为空");
        }
        if (StrUtil.isBlank(adminName)) {
            throw new MyException("管理员姓名不能为空");
        }
        if (StrUtil.isNotBlank(adminName)) {
            adminName = adminName.trim();
            if (adminName.length() > 10) {
                throw new MyException("管理员姓名长度不能超过10字");
            }
        }
        if (StrUtil.isBlank(adminIdCardType)) {
            throw new MyException("管理员证件类型不能为空");
        }
        if (StrUtil.isBlank(adminIdCard)) {
            throw new MyException("管理员证件号码不能为空");
        }
        if (StrUtil.equals("1",adminIdCardType)){
            if (!IdcardUtil.isValidCard(adminIdCard)) {
                throw new MyException("管理员身份证号码格式不正确");
            }
        }else {
            throw new MyException("根据运营商签名实名报备规则，管理员仅支持身份证");
        }
        if (ObjUtil.isNull(adminIdTermBegin)) {
            throw new MyException("管理员证件有效期不能为空");
        }
        if (ObjUtil.isNull(adminIdTermEnd)) {
            throw new MyException("管理员证件有效期不能为空");
        }
        if (StrUtil.isBlank(adminPhone)) {
            throw new MyException("管理员手机号不能为空");
        }
        if (!ValidateUtil.isMobile(adminPhone)) {
            throw new MyException("11位手机号格式不正确");
        }

    }
}
