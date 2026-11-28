package com.shumi365.digital.system.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

/**
 * @author qun
 */
@Schema(description = "用户")
@Data
public class SysUserBaseVo {

    @Schema(description = "用户id")
    private Long id;

    @Schema(description = "登录名")
    private String username;

    @Schema(description = "手机")
    private String mobile;

    @Schema(description = "邮箱")
    private String email;

    @Schema(description = "昵称/姓名")
    private String nickname;

    @Schema(description = "用户类型 1系统用户 2求职者用户 3单位用户 4院校用户")
    private Integer userType;

    @Schema(description = "机构id，根据用户类型区分，3为单位id，4为院校id")
    private Long institutionId;

    @Schema(description = "状态 默认0正常 1禁用")
    private Integer status;

    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Schema(description = "创建时间")
    private Date createTime;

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

    @Schema(description = "用户角色：1 - 销售 2 - 客服 3 - 运营")
    private String roleType;

    /************************字段翻译****************************/
    @Schema(description = "是否黑名单：0否1是")
    private int blacklistFlag;
}
