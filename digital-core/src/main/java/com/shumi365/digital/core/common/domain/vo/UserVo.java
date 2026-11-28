package com.shumi365.digital.core.common.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * @author qun
 */
@Data
@Accessors(chain = true)
public class UserVo {

    @Schema(description = "id")
    private String id;

    @Schema(description = "账号")
    private String username;

    @Schema(description = "昵称")
    private String nickname;
}
