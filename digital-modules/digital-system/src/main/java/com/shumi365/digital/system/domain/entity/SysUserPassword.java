package com.shumi365.digital.system.domain.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;
import com.shumi365.digital.core.base.BaseEntity;

/**
 * @author qun
 */
@Schema(description = "用户密码记录")
@Data
@Accessors(chain = true)
@TableName(value="sys_user_password")
public class SysUserPassword extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @Schema(description = "用户Id")
    private Long userId;

    @Schema(description = "密码")
    private String password;
}
