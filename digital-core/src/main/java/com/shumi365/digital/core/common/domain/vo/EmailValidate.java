package com.shumi365.digital.core.common.domain.vo;

import lombok.Data;

import java.io.Serializable;

/**
 * @author qun
 */
@Data
public class EmailValidate implements Serializable {

    private String username;

    private String email;

    private String validateUrl;

    private String code;

    private String fullUrl;

    private String operation;
}
