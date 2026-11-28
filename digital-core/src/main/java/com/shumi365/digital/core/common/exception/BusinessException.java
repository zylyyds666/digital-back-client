package com.shumi365.digital.core.common.exception;

import cn.hutool.core.util.StrUtil;
import lombok.Data;

/**
 * 业务异常
 * @author qun
 */
@Data
public class BusinessException extends RuntimeException {

    private String msg;

    public BusinessException(String msg) {
        super(msg);
        this.msg = msg;
    }

    public BusinessException(String msg, Object... arguments) {
        super(StrUtil.format(msg, arguments));
        this.msg = StrUtil.format(msg, arguments);
    }
}
