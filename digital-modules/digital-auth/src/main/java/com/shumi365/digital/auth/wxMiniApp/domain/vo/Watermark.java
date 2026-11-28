package com.shumi365.digital.auth.wxMiniApp.domain.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

import java.io.Serializable;

@Schema(description = "数据水印")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Accessors(chain = true)
public class Watermark implements Serializable {
  private static final long serialVersionUID = 2375642809946928650L;

  @Schema(description = "用户获取手机号操作的时间戳")
  private long timestamp;

  @Schema(description = "小程序appid")
  private String appid;
}
