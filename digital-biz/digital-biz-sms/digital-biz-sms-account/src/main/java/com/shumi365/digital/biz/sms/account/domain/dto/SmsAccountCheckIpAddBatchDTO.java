package com.shumi365.digital.biz.sms.account.domain.dto;

import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.exception.MyException;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.List;

/**
 * 批量添加客户绑定ip
 */
@Schema(description = "批量添加客户绑定ip")
@Accessors(chain = true)
@Data
public class SmsAccountCheckIpAddBatchDTO {

    @Schema(description = "客户账号")
    private String account;

    @Schema(description = "ips")
    private List<String> ips;

    /**
     * 检测参数
     */
    public void validate() {

        if (StrUtil.isBlank(account)) {
            throw new MyException("客户账号不能为空");
        }
    }
}
