package com.shumi365.digital.biz.sms.core.basic.domain.dto;

import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.utils.ValidateUtil;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

@Schema(description = "文本短信账号号码红名单新增参数")
@Data
public class TextSmsAccountMobileRedAddDTO {

    @Schema(description = "客户账号")
    @NotBlank(message = "客户账号不能为空")
    private String account;

    @Schema(description = "号码")
    @NotBlank(message = "号码不能为空")
    @Size(max = 11, message = "号码长度不能超过11字")
    @Pattern(regexp = ValidateUtil.regMobile, message = "11位手机号格式不正确")
    private String mobile;

    @Schema(description = "通道编号")
    @NotBlank(message = "通道编号不能为空")
    private String gateway;

    @Schema(description = "描述")
    @Size(max = 100, message = "描述长度不能超过100字")
    private String remark;

    /**
     * 检测参数
     * @param
     */
    public void validate() {


        if (StrUtil.isBlank(account)) {
            throw new MyException("客户账号不能为空");
        }
        if (StrUtil.isBlank(mobile)) {
            throw new MyException("号码不能为空");
        }
        mobile = mobile.trim();
        if (mobile.length() > 11) {
            throw new MyException("号码长度不能超过11字");
        }
        if (!ValidateUtil.isMobile(mobile)) {
            throw new MyException("11位手机号格式不正确");
        }
        if (StrUtil.isBlank(gateway)) {
            throw new MyException("通道编号不能为空");
        }
        if (StrUtil.isNotBlank(remark)) {
            remark = remark.trim();
            if (remark.length() > 100) {
                throw new MyException("描述长度不能超过100字");
            }
        }
    }
}
