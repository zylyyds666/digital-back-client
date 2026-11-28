package com.shumi365.digital.msg.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.domain.vo.Result;
import com.shumi365.digital.core.common.utils.ResultUtil;
import com.shumi365.digital.msg.domain.query.SmsLogPageQuery;
import com.shumi365.digital.msg.domain.vo.SmsLogVo;
import com.shumi365.digital.msg.service.ISmsLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author qun
 */
@Slf4j
@RestController
@Tag(name = "短信日志管理接口")
@RequestMapping("/sms/log")
public class SmsLogController {

    @Autowired
    private ISmsLogService smsLogService;

    @Operation(summary = "短信日志分页查询")
    @SaCheckPermission("sms:log:list")
    @GetMapping("/page")
    public Result<PageVo<SmsLogVo>> page(SmsLogPageQuery pageQuery) {
        PageVo<SmsLogVo> pageVo = smsLogService.listByPage(pageQuery);

        return ResultUtil.data(pageVo);
    }

    @Operation(summary = "获取详情")
    @SaCheckPermission("sms:log:query")
    @GetMapping("/{id}")
    public Result<SmsLogVo> get(@PathVariable Long id) {
        return ResultUtil.data(smsLogService.selectSmsLogById(id));
    }
}
