package com.shumi365.digital.biz.sms.material.domain.dto;

import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.enums.AimImageRateEnum;
import com.shumi365.digital.core.common.exception.MyException;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;

@Schema(description = "aim短信素材新增参数")
@Data
public class AimMaterialAddDTO {

    @Schema(description = "客户账号")
    @NotBlank(message = "客户账号不能为空")
    private String account;

    @Schema(description = "资源类型（image/video，对应接口 resourceType）")
    @NotBlank(message = "资源类型不能为空")
    private String resourceType;

    @Schema(description = "素材原始 URL（接口 fileUrl，长度预留冗余）")
    @NotBlank(message = "素材原始URL不能为空")
    private String originalFileUrl;

    @Schema(description = "图片比例（oneToOne/sixteenToNine 等，仅 image 类型必填）")
    private String imageRate;

    @Schema(description = "备注")
    @Size(max = 200, message = "备注长度不能超过100字")
    private String remark;

    /**
     * 检测参数
     *
     * @param
     */
    public void validate() {
        if (StrUtil.isBlank(account)) {
            throw new MyException("客户账号不能为空");
        }
        if (StrUtil.isBlank(resourceType)) {
            throw new MyException("资源类型不能为空");
        } else {
            if (StrUtil.equals(resourceType, "image")) {
                if (StrUtil.isBlank(imageRate)) {
                    throw new MyException("图片比例不能为空");
                }
                AimImageRateEnum.validate(imageRate);
            }
        }

        if (StrUtil.isBlank(originalFileUrl)) {
            throw new MyException("素材原始URL不能为空");
        }

        if (StrUtil.isNotBlank(remark)) {
            remark = remark.trim();
            if (remark.length() > 200) {
                throw new MyException("备注长度不能超过200字");
            }
        }
    }
}
