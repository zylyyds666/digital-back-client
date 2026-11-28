package com.shumi365.digital.core.common.exception;

import cn.hutool.core.util.StrUtil;
import lombok.Data;

/**
 * @author qun
 */
@Data
public class MyException extends RuntimeException {

    private String msg;

    public MyException(String msg) {
        super(msg);
        this.msg = msg;
    }

    public MyException(String msg, Object... arguments) {
        super(StrUtil.format(msg, arguments));
        this.msg = StrUtil.format(msg, arguments);
    }
}
