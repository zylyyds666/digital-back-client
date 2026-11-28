package com.shumi365.digital.system.domain.entity;

import com.baomidou.mybatisplus.annotation.FieldStrategy;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;
import com.shumi365.digital.core.base.BaseEntity;
import com.shumi365.digital.core.common.constant.CommonConstant;
import com.shumi365.digital.core.common.enums.DisableStatusEnum;
import com.shumi365.digital.core.common.enums.YesOrNoStatusEnum;
import com.shumi365.digital.core.common.utils.ValidateUtil;
import com.shumi365.digital.core.config.mybatisplus.CommonSm4CbcTypeHandler;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;
import java.util.Date;

/**
 * @author qun
 */
@Schema(description = "用户")
@Data
@Accessors(chain = true)
@TableName(value="sys_user", autoResultMap = true)
public class SysUser extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @Schema(description = "登录名")
    @Pattern(regexp = ValidateUtil.regUsername, message = "登录账号由字母开头，由字母、数字、下划线组成，长度在4-20位之间")
    private String username;

    @Schema(description = "密码")
    @NotNull(message = "密码不能为空")
    private String password;

    @Schema(description = "昵称")
    @NotBlank(message = "昵称不能为空")
    @Size(max = 20, message = "昵称长度不能超过20")
    private String nickname;

    @Schema(description = "手机")
    @TableField(insertStrategy = FieldStrategy.IGNORED, updateStrategy = FieldStrategy.IGNORED, typeHandler = CommonSm4CbcTypeHandler.class)
    private String mobile;

    @Schema(description = "邮箱")
    @TableField(insertStrategy = FieldStrategy.IGNORED, updateStrategy = FieldStrategy.IGNORED, typeHandler = CommonSm4CbcTypeHandler.class)
    private String email;

    @Schema(description = "用户类型 1系统用户 2求职者用户 3单位用户 4院校用户")
    private Integer userType;

    @Schema(description = "机构id，根据用户类型区分，3为单位id，4为院校id")
    private Long institutionId;

    @Schema(description = "状态 默认0正常 1禁用")
    private Integer status = DisableStatusEnum.NORMAL.getValue();

    @Schema(description = "用户头像")
    private String avatar = CommonConstant.USER_DEFAULT_AVATAR;

    @Schema(description = "超级管理员 0：否 1：是")
    private Integer adminFlag = YesOrNoStatusEnum.NO.getValue();

    @Schema(description = "登录ip")
    private String loginIp;

    @Schema(description = "登录地点")
    private String loginAddress;

    @Schema(description = "设备类型")
    private String loginDevice;

    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Schema(description = "登录时间")
    private Date loginTime;

    @Schema(description = "微信唯一标识unionId")
    private String unionId;

    @Schema(description = "用户角色：1 - 销售 2 - 客服 3 - 运营")
    private String roleType;


    /************************字段翻译****************************/
    @Schema(description = "是否黑名单：0否1是")
    @TableField(exist = false)
    private int blacklistFlag;
}
