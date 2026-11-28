package com.shumi365.digital.web.unit.product.sms.textsms.account.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import com.shumi365.digital.biz.sms.account.domain.dto.SmsAccountCheckIpAddBatchDTO;
import com.shumi365.digital.biz.sms.account.domain.dto.SmsAccountCheckIpAddDTO;
import com.shumi365.digital.biz.sms.account.domain.dto.SmsAccountCheckIpUpdateDTO;
import com.shumi365.digital.biz.sms.account.domain.entity.SmsAccount;
import com.shumi365.digital.biz.sms.account.domain.entity.SmsAccountCheckIp;
import com.shumi365.digital.biz.sms.account.service.ISmsAccountCheckIpService;
import com.shumi365.digital.biz.sms.account.service.ISmsAccountService;
import com.shumi365.digital.core.common.annotation.OperateLog;
import com.shumi365.digital.core.common.domain.vo.Result;
import com.shumi365.digital.core.common.enums.OperateLogTypeEnum;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.utils.ResultUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.util.List;

@Slf4j
@RestController
@Tag(name = "客户文本短信账号绑定ip管理接口")
@RequestMapping("/textSms/account/checkIp")
public class TextSmsAccountCheckIpController {

    @Autowired
    private ISmsAccountCheckIpService smsAccountCheckIpService;

    @Autowired
    private ISmsAccountService smsAccountService;

    @Operation(summary = "分页查询")
    @GetMapping("/list/{account}")
    public Result<List<SmsAccountCheckIp>> list(@PathVariable @NotBlank String account) {
        return ResultUtil.data(smsAccountCheckIpService.selectListByAccount(account));
    }

    @OperateLog(name = "添加绑定ip", type = OperateLogTypeEnum.INSERT)
    @Operation(summary = "添加")
    @PostMapping
    public Result<Object> add(@RequestBody @Valid SmsAccountCheckIpAddDTO addDTO) {
        SmsAccount smsAccount = smsAccountService.selectByAccount(addDTO.getAccount());
        if (null == smsAccount) {
            throw new MyException("客户账号不存在");
        }
        smsAccountCheckIpService.addSmsAccountCheckIp(addDTO);

        return ResultUtil.success("添加成功");
    }

    @OperateLog(name = "批量添加绑定ip", type = OperateLogTypeEnum.INSERT)
    @Operation(summary = "批量添加")
    @PostMapping("/batch")
    public Result<Object> addBatch(@RequestBody @Valid SmsAccountCheckIpAddBatchDTO addBatchDTO) {
        SmsAccount smsAccount = smsAccountService.selectByAccount(addBatchDTO.getAccount());
        if (null == smsAccount) {
            throw new MyException("客户账号不存在");
        }

        smsAccountCheckIpService.addBatchSmsAccountCheckIp(addBatchDTO);

        return ResultUtil.success("添加成功");
    }


    @OperateLog(name = "修改绑定ip", type = OperateLogTypeEnum.UPDATE)
    @Operation(summary = "修改")
    @PutMapping
    public Result<Object> update(@RequestBody @Valid SmsAccountCheckIpUpdateDTO updateDTO) {
        smsAccountCheckIpService.updateSmsAccountCheckIp(updateDTO);

        return ResultUtil.success("修改成功");
    }

    @OperateLog(name = "删除绑定ip", type = OperateLogTypeEnum.DELETE)
    @Operation(summary = "删除绑定ip")
    @DeleteMapping("/{ids}")
    public Result<Object> delByIds(@PathVariable @NotNull Long[] ids) {
        smsAccountCheckIpService.deleteSmsAccountCheckIpById(ids);
        return ResultUtil.success("删除成功");
    }
}
