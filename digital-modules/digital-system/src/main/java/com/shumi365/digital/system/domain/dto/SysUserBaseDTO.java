package com.shumi365.digital.system.domain.dto;

import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import com.shumi365.digital.core.common.constant.CommonConstant;
import com.shumi365.digital.core.common.enums.DisableStatusEnum;
import com.shumi365.digital.core.common.enums.UserTypeEnum;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.utils.SmCryptoUtil;
import com.shumi365.digital.core.common.utils.ValidateUtil;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

/**
 * 用户基础参数
 */
@Schema(description = "用户基础参数")
@Data
public class SysUserBaseDTO {

    @Schema(description = "登录账号")
    @Pattern(regexp = ValidateUtil.regUsername, message = "登录账号由字母开头，由字母、数字、下划线组成，长度在4-20位之间")
    private String username;

    @Schema(description = "昵称")
    @NotBlank(message = "昵称不能为空")
    @Size(max = 20, message = "昵称长度不能超过20")
    private String nickname;

    @Schema(description = "手机")
    @NotBlank(message = "手机不能为空")
    private String mobile;

    @Schema(description = "邮箱")
    @Pattern(regexp = ValidateUtil.regEmail, message = "邮箱格式不正确")
    private String email;

    @Schema(description = "用户类型：1系统用户 2求职者用户 3单位用户 4院校用户")
    @Hidden
    private Integer userType;

    @Schema(description = "机构id，根据用户类型区分，3为单位id，4为院校id")
    @Hidden
    private Long institutionId;

    @Schema(description = "状态 默认0正常 1禁用")
    private Integer status = DisableStatusEnum.NORMAL.getValue();

    @Schema(description = "用户头像")
    @Hidden
    private String avatar = CommonConstant.USER_DEFAULT_AVATAR;

    @Schema(description = "所属角色")
    private Long[] roleId;

    /**
     * 检测参数
     * @param
     */
    public void validate() {
        if (StrUtil.isBlank(username)) {
            throw new MyException("登录账号不能为空");
        }
        if (!ValidateUtil.isUsername(username)) {
            throw new MyException("登录账号由字母开头，由字母、数字、下划线组成，长度在4-20位之间");
        }

        if (StrUtil.isBlank(nickname)) {
            throw new MyException("昵称不能为空");
        }
        if (this.nickname.length() > 20) {
            throw new MyException("昵称长度不能超过20");
        }
        if (StrUtil.isBlank(mobile)) {
            throw new MyException("手机不能为空");
        }
        // SM2解密
        String mobileDecrypt = SmCryptoUtil.doSm2Decrypt(mobile);
        if (StrUtil.isBlank(mobileDecrypt)) {
            throw new MyException("手机解密失败");
        }
        mobile = mobileDecrypt;
        if (!ValidateUtil.isMobile(mobile)) {
            throw new MyException("11位手机号格式不正确");
        }
        if (StrUtil.isNotBlank(email) && !ValidateUtil.isEmail(this.email)) {
            throw new MyException("邮箱格式不正确");
        }
        if (ObjUtil.isNull(userType)) {
            throw new MyException("用户类型不能为空");
        }
        UserTypeEnum.validate(userType);
        /*if (ObjUtil.equal(UserTypeEnum.UNIT.getValue(), userType) && ObjUtil.isNull(institutionId)) {
            throw new MyException("单位id不能为空");
        }
        if (ObjUtil.equal(UserTypeEnum.UNIVERSITY.getValue(), userType) && ObjUtil.isNull(institutionId)) {
            throw new MyException("院校id不能为空");
        }*/
    }
}
