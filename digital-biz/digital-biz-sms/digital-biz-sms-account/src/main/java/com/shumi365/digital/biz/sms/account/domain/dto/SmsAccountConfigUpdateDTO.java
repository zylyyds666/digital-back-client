package com.shumi365.digital.biz.sms.account.domain.dto;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.exception.MyException;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * 修改账号配置参数
 */
@Schema(description = "修改账号配置")
@Data
public class SmsAccountConfigUpdateDTO {

    @Schema(description = "客户账号")
    @NotBlank(message = "客户账号不能为空")
    private String account;

    @Schema(description = "签名类型：0-自定义 1-匹配签名 2-签名扩展对应 3-服务端设置签名扩展")
    @NotNull(message = "签名类型不能为空")
    private Integer signType;

    @Schema(description = "号码白名单状态：0-关闭 1-开启")
    @NotNull(message = "号码白名单状态不能为空")
    private Integer mobileWhiteStatus;

    @Schema(description = "携号转网状态：0-关闭 1-开启")
    @NotNull(message = "携号转网状态不能为空")
    private Integer npStatus;

    @Schema(description = "失败重发状态：0-关闭 1-开启")
    @NotNull(message = "失败重发状态不能为空")
    private Integer resendStatus;

    @Schema(description = "失败重发Id，当失败重发状态为1时必填")
    private Long resendId;

    @Schema(description = "关键词过滤状态：0-否 1-是")
    @NotNull(message = "关键词过滤状态不能为空")
    private Integer keywordStatus;

    @Schema(description = "关键词分组id，当关键词过滤状态为1时必填")
    private Long keywordGroupId;

    @Schema(description = "双签名拦截：0-否 1-是")
    @NotNull(message = "双签名拦截不能为空")
    private Integer doubleSignFlag;

    @Schema(description = "审核类型：0-进入审核 1-直接拦截")
    @NotNull(message = "审核类型不能为空")
    private Integer auditingType;

    /**
     * 检测参数
     */
    public void validate() {
        if (StrUtil.isBlank(account)) {
            throw new MyException("账号不能为空");
        }
        if (ObjUtil.isNull(signType)) {
            throw new MyException("签名类型不能为空");
        }
        if (ObjUtil.isNull(mobileWhiteStatus)) {
            throw new MyException("号码白名单状态不能为空");
        }
        if (ObjUtil.isNull(npStatus)) {
            throw new MyException("携号转网状态不能为空");
        }
        if (ObjUtil.isNull(resendStatus)) {
            throw new MyException("失败重发状态不能为空");
        }
        if (ObjUtil.isNull(keywordStatus)) {
            throw new MyException("关键词过滤状态不能为空");
        }
        if (ObjUtil.isNull(doubleSignFlag)) {
            throw new MyException("双签名拦截不能为空");
        }
    }
}
