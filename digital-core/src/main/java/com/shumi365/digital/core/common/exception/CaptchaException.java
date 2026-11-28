package com.shumi365.digital.core.common.exception;

import lombok.Data;

/**
 * @author qun
 */
@Data
public class CaptchaException extends RuntimeException {

    private String msg;

    public CaptchaException(String msg) {
        super(msg);
        this.msg = msg;
    }
}
