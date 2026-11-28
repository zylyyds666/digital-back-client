package com.shumi365.digital.core.common.exception;

import lombok.Data;

/**
 * @author qun
 */
@Data
public class LimitException extends RuntimeException {

    private String msg;

    public LimitException(String msg) {
        super(msg);
        this.msg = msg;
    }
}
