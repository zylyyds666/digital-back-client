package com.shumi365.digital.web.unit.contact.domain.dto;

import lombok.Data;

@Data
public class ContactMoveToGroupDTO {
    private String ids;      // 直接接收数组，不用逗号分割
    private Long groupId;        // 分组ID
}
