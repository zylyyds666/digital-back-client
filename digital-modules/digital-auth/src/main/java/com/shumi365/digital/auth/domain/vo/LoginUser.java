package com.shumi365.digital.auth.domain.vo;

import cn.hutool.core.util.ArrayUtil;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.util.Date;

/**
 * 登录用户实体类
 */
@Schema(description = "登录用户")
@Data
public class LoginUser implements Serializable {

    @Schema(description = "用户id")
    private Long userId;

    @Schema(description = "登录名")
    private String username;

    @Schema(description = "密码hash值")
    private String password;

    @Schema(description = "昵称")
    private String nickname;

    @Schema(description = "手机")
    private String mobile;

    @Schema(description = "邮箱")
    private String email;

    @Schema(description = "用户类型 1系统用户 2求职者用户 3单位用户 4院校用户")
    private Integer userType;

    @Schema(description = "机构id，根据用户类型区分，3为单位id，4为院校id")
    private Long institutionId;

    @Schema(description = "状态 默认0正常 1禁用")
    private Integer status;

    @Schema(description = "用户头像")
    private String avatar;

    @Schema(description = "登录ip")
    private String loginIp;

    @Schema(description = "登录时间")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date loginTime;

    @Schema(description = "创建时间")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date createTime;

    @Schema(description = "角色集合")
    private String[] roles = ArrayUtil.newArray(String.class, 0);

    @Schema(description = "权限集合")
    private String[] permissions = ArrayUtil.newArray(String.class, 0);
}
