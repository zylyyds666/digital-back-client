package com.shumi365.digital.auth.wxMiniApp.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

@Schema(description = "接口调用凭据")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Accessors(chain = true)
public class WxMaAccessTokenVo implements Serializable {

  @Schema(description = "获取到的凭证")
  private String access_token;

  @Schema(description = "凭证有效时间，单位：秒。目前是7200秒之内的值。")
  private int expires_in;
}
