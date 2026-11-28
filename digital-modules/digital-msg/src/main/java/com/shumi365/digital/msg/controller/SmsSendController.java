package com.shumi365.digital.msg.controller;

import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import com.shumi365.digital.msg.service.ISmsLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author qun
 */
@Slf4j
@RestController
@Tag(name = "短信发送管理接口")
@RequestMapping("/sms/send")
public class SmsSendController {

    @Autowired
    private ISmsLogService smsLogService;
}
