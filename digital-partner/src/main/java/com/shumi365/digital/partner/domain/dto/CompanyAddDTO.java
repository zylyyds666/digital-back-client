package com.shumi365.digital.partner.domain.dto;

import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.exception.MyException;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

@Schema(description = "添加公司参数")
@Data
public class CompanyAddDTO {

    @Schema(description = "公司名称")
    @NotBlank(message = "公司名称不能为空")
    @Size(max = 30, message = "公司名称长度不能超过30字")
    private String companyName;

    @Schema(description = "统一社会信用代码")
    @NotBlank(message = "统一社会信用代码不能为空")
    @Size(max = 20, message = "统一社会信用代码长度不能超过20字")
    private String unifiedSocialCreditCode;

    @Schema(description = "联系人")
    @NotBlank(message = "联系人不能为空")
    @Size(max = 20, message = "联系人长度不能超过20字")
    private String contact;

    @Schema(description = "联系电话")
    @NotBlank(message = "联系电话不能为空")
    @Size(max = 20, message = "联系电话长度不能超过20字")
    private String telephone;

    @Schema(description = "地址")
    @NotBlank(message = "地址不能为空")
    @Size(max = 100, message = "地址长度不能超过100字")
    private String address;

    @Schema(description = "备注")
    @Size(max = 1000, message = "备注长度不能超过1000字")
    private String remark;

    /**
     * 检测参数
     */
    public void validate() {
        if (StrUtil.isBlank(companyName)) {
            throw new MyException("公司名称不能为空");
        }
        companyName = companyName.trim();
        if (companyName.length() > 30) {
            throw new MyException("公司名称长度不能超过30字");
        }

        if (StrUtil.isBlank(unifiedSocialCreditCode)) {
            throw new MyException("统一社会信用代码不能为空");
        }
        unifiedSocialCreditCode = unifiedSocialCreditCode.trim();
        if (unifiedSocialCreditCode.length() > 20) {
            throw new MyException("统一社会信用代码长度不能超过20字");
        }

        if (StrUtil.isBlank(contact)) {
            throw new MyException("联系人不能为空");
        }
        contact = contact.trim();
        if (contact.length() > 20) {
            throw new MyException("联系人长度不能超过20字");
        }

        if (StrUtil.isBlank(telephone)) {
            throw new MyException("联系电话不能为空");
        }
        telephone = telephone.trim();
        if (telephone.length() > 20) {
            throw new MyException("联系电话长度不能超过20字");
        }

        if (StrUtil.isBlank(address)) {
            throw new MyException("地址不能为空");
        }
        address = address.trim();
        if (address.length() > 100) {
            throw new MyException("地址长度不能超过100字");
        }

        if (StrUtil.isNotBlank(remark)) {
            remark = remark.trim();
            if (remark.length() > 1000) {
                throw new MyException("备注长度不能超过1000字");
            }
        }
    }
}
