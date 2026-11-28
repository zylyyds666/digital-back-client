package com.shumi365.digital.auth.domain.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.util.Date;

/**
 * 更新登录用户DTO
 */
@Data
public class AuthUpdateLoginUserDTO {

    @Schema(description = "用户id")
    private Long userId;

    @Schema(description = "ip")
    private String loginIp;

    @Schema(description = "操作地点")
    private String loginAddress;

    @Schema(description = "设备类型")
    private String loginDevice;

    @Schema(description = "登录时间")
    @JsonFormat(timezone = "GMT+8", pattern = "yyyy-MM-dd HH:mm:ss")
    @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date loginTime;

    /**
     * 检测参数
     * @param
     */
    public void validate() {
    }
}
