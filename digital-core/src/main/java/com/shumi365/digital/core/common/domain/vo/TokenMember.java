package com.shumi365.digital.core.common.domain.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * @author qun
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TokenMember implements Serializable {

    private String username;

    private Integer platform;
}
