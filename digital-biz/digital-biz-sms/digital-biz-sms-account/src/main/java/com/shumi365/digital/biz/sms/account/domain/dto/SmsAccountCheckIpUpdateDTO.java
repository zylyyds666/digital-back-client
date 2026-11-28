package com.shumi365.digital.biz.sms.account.domain.dto;

import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.utils.IpUtil;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 修改客户绑定ip
 */
@Schema(description = "修改客户绑定ip")
@Accessors(chain = true)
@Data
public class SmsAccountCheckIpUpdateDTO {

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
        ip = ip.trim();
        if (!IpUtil.isValidIpv4(ip)) {
            throw new MyException("ip格式错误：" + ip);
        }

    }
}
