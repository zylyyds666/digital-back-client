package com.shumi365.digital.auth.domain.dto;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.utils.SmCryptoUtil;
import com.shumi365.digital.core.common.utils.ValidateUtil;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;

/**
 * 修改手机号参数
 */
@Schema(description = "修改手机号参数")
@Data
public class AuthUpdatePhoneDTO {

    @Schema(description = "新手机号")
    @NotBlank(message = "新手机号不能为空")
//    @Pattern(regexp = ValidateUtil.regMobile, message = "11位手机号格式不正确")
    private String mobile;

    @Schema(description = "验证码")
    @NotBlank(message = "验证码不能为空")
    private String captchaCode;

    @Schema(description = "唯一标识")
    @NotBlank(message = "唯一标识不能为空")
    private String captchaCodeKey;

    @Schema(description = "用户id")
    @Hidden
    private Long userId;

    /**
     * 检测参数
     *
     * @param
     */
    public void validate() {
        if (StrUtil.isBlank(mobile)) {
            throw new MyException("新手机号不能为空");
        }

        String mobileDecrypt = SmCryptoUtil.doSm2Decrypt(mobile);
        mobile = mobileDecrypt;
        if (!ValidateUtil.isMobile(mobile)) {
            throw new MyException("11位手机号格式不正确");
        }
        if (StrUtil.isBlank(captchaCode)) {
            throw new MyException("验证码不能为空");
        }
        if (StrUtil.isBlank(captchaCodeKey)) {
            throw new MyException("唯一标识不能为空");
        }
        if (ObjUtil.isNull(userId)) {
            throw new MyException("用户id不能为空");
        }
    }
}
