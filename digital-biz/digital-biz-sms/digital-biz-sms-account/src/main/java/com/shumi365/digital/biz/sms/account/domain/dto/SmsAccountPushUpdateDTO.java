package com.shumi365.digital.biz.sms.account.domain.dto;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.exception.MyException;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * 修改账号推送参数
 */
@Schema(description = "修改账号推送")
@Data
public class SmsAccountPushUpdateDTO {

    @Schema(description = "客户账号")
    @NotBlank(message = "客户账号不能为空")
    private String account;

    @Schema(description = "推送状态报告状态：0-启用 1-禁用")
    @NotNull(message = "推送状态报告状态不能为空")
    private Integer pushReportStatus;

    @Schema(description = "推送上行状态：0-启用 1-禁用")
    @NotNull(message = "推送上行状态不能为空")
    private Integer pushMoStatus;

    @Schema(description = "推送签名审核状态：0-启用 1-禁用")
    @NotNull(message = "推送签名审核状态不能为空")
    private Integer pushSignStatus;

    @Schema(description = "推送模板审核状态：0-启用 1-禁用")
    @NotNull(message = "推送模板审核状态不能为空")
    private Integer pushTemplateStatus;

    @Schema(description = "推送状态报告地址")
    private String pushReportUrl;

    @Schema(description = "推送上行地址")
    private String pushMoUrl;

    @Schema(description = "推送签名审核地址")
    private String pushSignUrl;

    @Schema(description = "推送模板审核地址")
    private String pushTemplateUrl;

    /**
     * 检测参数
     */
    public void validate() {
        if (StrUtil.isBlank(account)) {
            throw new MyException("账号不能为空");
        }
        if (ObjUtil.isNull(pushReportStatus)) {
            throw new MyException("推送状态报告状态不能为空");
        }
        if (ObjUtil.isNull(pushMoStatus)) {
            throw new MyException("推送上行状态不能为空");
        }
        if (ObjUtil.isNull(pushSignStatus)) {
            throw new MyException("推送签名审核状态不能为空");
        }
        if (ObjUtil.isNull(pushTemplateStatus)) {
            throw new MyException("推送模板审核状态不能为空");
        }
    }
}
