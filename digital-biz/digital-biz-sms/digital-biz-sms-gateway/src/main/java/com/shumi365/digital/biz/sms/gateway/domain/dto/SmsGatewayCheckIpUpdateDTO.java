package com.shumi365.digital.biz.sms.gateway.domain.dto;

import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.exception.MyException;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 修改通道绑定ip
 */
@Schema(description = "修改通道绑定ip")
@Accessors(chain = true)
@Data
public class SmsGatewayCheckIpUpdateDTO {

    @Schema(description = "id")
    private Long id;

    @Schema(description = "ip")
    private String ip;

    /**
     * 检测参数
     */
    public void validate() {

        if (StrUtil.isBlank(ip)) {
            throw new MyException("ip不能为空");
        }

    }
}
