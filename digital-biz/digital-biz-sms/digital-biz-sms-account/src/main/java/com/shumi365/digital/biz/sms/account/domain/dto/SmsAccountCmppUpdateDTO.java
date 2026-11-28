package com.shumi365.digital.biz.sms.account.domain.dto;

import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.utils.NumberUtil;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import javax.validation.constraints.NotBlank;

/**
 * 修改接口账号CMPP协议参数
 */
@Schema(description = "修改接口账号CMPP协议参数")
@Data
public class SmsAccountCmppUpdateDTO {

    @Schema(description = "客户账号")
    @NotBlank(message = "客户账号不能为空")
    private String account;

    @Schema(description = "服务代码")
    private String srcId;

    @Schema(description = "连接数")
    private int socketCount;

    @Schema(description = "最大速率")
    private int speed;

    /**
     * 检测参数
     */
    public void validate() {
        if (StrUtil.isBlank(account)) {
            throw new MyException("接口账号不能为空");
        }

        if (StrUtil.isBlank(srcId)) {
            srcId = "";
        }
        srcId = srcId.trim();
        if (srcId.length() > 20) {
            throw new MyException("服务代码长度不能超过20位");
        }
        if (!NumberUtil.isNumeric(srcId)) {
            throw new MyException("服务代码只能数字");
        }

        if (socketCount <= 0) {
            socketCount = 1;
        }

        if (speed <= 0) {
            speed = 100;
        }

    }
}
