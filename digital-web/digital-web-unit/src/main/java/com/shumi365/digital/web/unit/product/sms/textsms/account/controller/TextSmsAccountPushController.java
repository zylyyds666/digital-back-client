package com.shumi365.digital.web.unit.product.sms.textsms.account.controller;

import com.shumi365.digital.auth.utils.LoginUtil;
import com.shumi365.digital.biz.sms.account.domain.dto.SmsAccountPushUpdateDTO;
import com.shumi365.digital.biz.sms.account.domain.entity.SmsAccountPush;
import com.shumi365.digital.biz.sms.account.service.ISmsAccountPushService;
import com.shumi365.digital.core.common.annotation.OperateLog;
import com.shumi365.digital.core.common.domain.vo.Result;
import com.shumi365.digital.core.common.enums.OperateLogTypeEnum;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.utils.ResultUtil;
import com.shumi365.digital.system.domain.entity.SysUserPartner;
import com.shumi365.digital.system.service.ISysUserPartnerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;

/**
 * @author qun
 */
@Slf4j
@RestController
@Tag(name = "客户文本短信账号推送管理接口")
@RequestMapping("/textSms/account/push")
public class TextSmsAccountPushController {

    @Autowired
    private ISmsAccountPushService smsAccountPushService;

    @Autowired
    private ISysUserPartnerService sysUserPartnerService;

    @Operation(summary = "获取")
    @GetMapping("/{account}")
    public Result<SmsAccountPush> info(@PathVariable @NotBlank String account) {
        SmsAccountPush smsAccountPush = smsAccountPushService.selectByAccount(account.trim());
        SysUserPartner sysUserPartner = sysUserPartnerService.selectByUserId(LoginUtil.getLoginUserId());
        if (null == sysUserPartner) {
            throw new MyException("客户信息不存在");
        }

        if (!smsAccountPush.getCustomerId().equals(sysUserPartner.getPartnerId())) {
            throw new MyException("当前账号不属于该客户");
        }
        return ResultUtil.data(smsAccountPush);
    }

    @OperateLog(name="修改账号推送", type=OperateLogTypeEnum.UPDATE)
    @Operation(summary = "修改")
    @PutMapping
    public Result<Object> update(@RequestBody @Valid SmsAccountPushUpdateDTO smsAccountPushUpdateDTO) {
        smsAccountPushService.updateAccountPush(smsAccountPushUpdateDTO);

        return ResultUtil.success("修改成功");
    }
}
