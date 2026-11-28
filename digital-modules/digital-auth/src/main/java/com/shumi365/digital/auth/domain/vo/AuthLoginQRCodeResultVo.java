package com.shumi365.digital.auth.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;
import com.shumi365.digital.core.common.enums.YesOrNoStatusEnum;

/**
 * 获取微信小程序登录码结果VO
 */
@Schema(description = "获取微信小程序登录码结果VO")
@Accessors(chain = true)
@Data
public class AuthLoginQRCodeResultVo {

    @Schema(description = "uuid")
    private String uuid;

    @Schema(description = "扫码结果：0未扫码 1已登录 2已扫码")
    private Integer status = YesOrNoStatusEnum.NO.getValue();

    @Schema(description = "token，当status为1时有值")
    private String token;
}
