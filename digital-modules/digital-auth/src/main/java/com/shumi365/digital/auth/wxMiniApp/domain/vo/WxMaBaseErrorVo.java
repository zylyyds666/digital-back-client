package com.shumi365.digital.auth.wxMiniApp.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

@Schema(description = "微信通用错误")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Accessors(chain = true)
public class WxMaBaseErrorVo implements Serializable {

  @Schema(description = "错误码")
  private String errcode;

  @Schema(description = "错误信息")
  private String errmsg;
}
