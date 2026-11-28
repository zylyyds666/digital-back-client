package com.shumi365.digital.auth.wxMiniApp.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import java.io.Serializable;

@Schema(description = "微信用户绑定的手机号相关信息")
@Data
public class WxMaPhoneNumberInfo implements Serializable {
  private static final long serialVersionUID = 6719822331555402137L;

  @Schema(description = "用户绑定的手机号（国外手机号会有区号）")
  private String phoneNumber;

  @Schema(description = "没有区号的手机号")
  private String purePhoneNumber;

  @Schema(description = "区号")
  private String countryCode;

  @Schema(description = "数据水印")
  private Watermark watermark;
}
