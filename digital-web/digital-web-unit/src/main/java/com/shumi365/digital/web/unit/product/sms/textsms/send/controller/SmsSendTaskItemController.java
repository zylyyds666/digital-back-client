package com.shumi365.digital.web.unit.product.sms.textsms.send.controller;

import com.shumi365.digital.auth.utils.LoginUtil;
import com.shumi365.digital.biz.sms.send.domain.entity.SmsSendTask;
import com.shumi365.digital.biz.sms.send.domain.entity.SmsSendTaskItem;
import com.shumi365.digital.biz.sms.send.domain.query.SmsSendTaskItemPageQuery;
import com.shumi365.digital.biz.sms.send.service.ISmsSendTaskItemService;
import com.shumi365.digital.biz.sms.send.service.ISmsSendTaskService;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.domain.vo.Result;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.utils.ResultUtil;
import com.shumi365.digital.system.domain.entity.SysUserPartner;
import com.shumi365.digital.system.service.ISysUserPartnerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.constraints.NotNull;

/**
 * 短信群发任务明细管理接口(客户端)
 */
@Slf4j
@RestController
@Tag(name = "短信群发任务明细管理接口(客户端)")
@RequestMapping("/smsSend/taskItem")
public class SmsSendTaskItemController {

    @Autowired
    private ISmsSendTaskItemService taskItemService;

    @Autowired
    private ISmsSendTaskService taskService;

    @Autowired
    private ISysUserPartnerService sysUserPartnerService;

    /**
     * 获取当前登录用户的客户Id并校验任务归属
     */
    private Long getAndValidateCustomerId(Long taskId) {
        SysUserPartner sysUserPartner = sysUserPartnerService.selectByUserId(LoginUtil.getLoginUserId());
        if (null == sysUserPartner) {
            throw new MyException("客户信息不存在");
        }
        // 校验任务是否属于当前客户
        SmsSendTask task = taskService.getById(taskId);
        if (null == task || !sysUserPartner.getPartnerId().equals(task.getCustomerId())) {
            throw new MyException("无权查看该任务的明细");
        }
        return sysUserPartner.getPartnerId();
    }

    @Operation(summary = "分页查询任务明细")
    @GetMapping("/page")
    public Result<PageVo<SmsSendTaskItem>> page(SmsSendTaskItemPageQuery pageQuery) {
        if (pageQuery.getTaskId() != null) {
            getAndValidateCustomerId(pageQuery.getTaskId());
        }
        return ResultUtil.data(taskItemService.listByPage(pageQuery));
    }

    @Operation(summary = "获取任务统计(各状态数量)")
    @GetMapping("/count/{taskId}")
    public Result<Object> countByStatus(@PathVariable @NotNull Long taskId) {
        getAndValidateCustomerId(taskId);
        int pending = taskItemService.countByStatus(taskId, "PENDING");
        int sending = taskItemService.countByStatus(taskId, "SENDING");
        int success = taskItemService.countByStatus(taskId, "SUCCESS");
        int fail = taskItemService.countByStatus(taskId, "FAIL");
        java.util.Map<String, Object> result = new java.util.LinkedHashMap<>();
        result.put("pending", pending);
        result.put("sending", sending);
        result.put("success", success);
        result.put("fail", fail);
        result.put("total", pending + sending + success + fail);
        return ResultUtil.data(result);
    }
}
