package com.shumi365.digital.system.domain.dto;

import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.enums.PartnerCategoryEnum;
import com.shumi365.digital.core.common.exception.MyException;
import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

@Schema(description = "单位端合作伙伴添加参数")
@Data
public class UnitPartnerAddDTO {

    @Schema(description = "分类：custom-客户 supplier-供应商")
    @Hidden
    private String category;

    @Schema(description = "合作伙伴名称")
    @NotBlank(message = "合作伙伴名称不能为空")
    @Size(max = 50, message = "合作伙伴名称长度不能超过50字")
    private String partnerName;

    @Schema(description = "统一社会信用代码")
    @NotBlank(message = "统一社会信用代码不能为空")
    private String unifiedSocialCreditCode;

    @Schema(description = "行业分类")
    @NotBlank(message = "行业分类不能为空")
    private String industry;

    @Schema(description = "注册地址")
    @Size(max = 100, message = "注册地址长度不能超过100字")
    private String registeredAddress;

    @Schema(description = "办公地址")
    @Size(max = 100, message = "办公地址长度不能超过100字")
    private String officeAddress;

    @Schema(description = "备注")
    @Size(max = 500, message = "备注长度不能超过500字")
    private String memo;

    @Schema(description = "用户id")
    @Hidden
    private Long userId;

    /**
     * 检测参数
     */
    public void validate() {

        if (StrUtil.isBlank(category)) {
            throw new MyException("分类不能为空");
        }
        category = category.trim();
        PartnerCategoryEnum.validate(category);

        if (StrUtil.isBlank(partnerName)) {
            throw new MyException("合作伙伴不能为空");
        }
        partnerName = partnerName.trim();
        if (partnerName.trim().length() > 50) {
            throw new MyException("合作伙伴长度不能超过50字");
        }

        if (StrUtil.isBlank(unifiedSocialCreditCode)) {
            throw new MyException("统一社会信用代码不能为空");
        }
        unifiedSocialCreditCode = unifiedSocialCreditCode.trim();

        if (StrUtil.isBlank(industry)) {
            throw new MyException("行业分类不能为空");
        }
        industry = industry.trim();

        if (StrUtil.isNotBlank(registeredAddress)) {
            registeredAddress = registeredAddress.trim();
            if (registeredAddress.trim().length() > 100) {
                throw new MyException("注册地址长度不能超过100字");
            }
        }

        if (StrUtil.isNotBlank(officeAddress)) {
            officeAddress = officeAddress.trim();
            if (officeAddress.trim().length() > 100) {
                throw new MyException("办公地址长度不能超过100字");
            }
        }

        if (StrUtil.isNotBlank(memo)) {
            memo = memo.trim();
            if (memo.trim().length() > 500) {
                throw new MyException("备注长度不能超过500字");
            }
        }
    }
}
