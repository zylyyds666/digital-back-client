package com.shumi365.digital.system.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import com.shumi365.digital.core.base.BaseEntityVo;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

@Schema(description = "用户密码记录")
@Data
public class SysUserPasswordVo extends BaseEntityVo {
    private static final long serialVersionUID = 1L;

    @Schema(description = "用户Id")
    private Long userId;

    @Schema(description = "密码")
    private String password;
}
