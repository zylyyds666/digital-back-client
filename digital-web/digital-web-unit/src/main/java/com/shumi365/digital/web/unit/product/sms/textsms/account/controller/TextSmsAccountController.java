package com.shumi365.digital.web.unit.product.sms.textsms.account.controller;

import cn.hutool.core.util.ArrayUtil;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.shumi365.digital.auth.utils.LoginUtil;
import com.shumi365.digital.biz.sms.account.domain.dto.SmsAccountAddDTO;
import com.shumi365.digital.biz.sms.account.domain.dto.SmsAccountCmppUpdateDTO;
import com.shumi365.digital.biz.sms.account.domain.dto.SmsAccountRouterUpdateDTO;
import com.shumi365.digital.biz.sms.account.domain.dto.SmsAccountUpdateDTO;
import com.shumi365.digital.biz.sms.account.domain.entity.SmsAccount;
import com.shumi365.digital.biz.sms.account.domain.entity.SmsAccountCmpp;
import com.shumi365.digital.biz.sms.account.domain.entity.SmsAccountHttp;
import com.shumi365.digital.biz.sms.account.domain.query.SmsAccountPageQuery;
import com.shumi365.digital.biz.sms.account.service.ISmsAccountCmppService;
import com.shumi365.digital.biz.sms.account.service.ISmsAccountHttpService;
import com.shumi365.digital.biz.sms.account.service.ISmsAccountService;
import com.shumi365.digital.biz.sms.core.router.domain.entity.TextSmsRouter;
import com.shumi365.digital.biz.sms.core.router.service.ITextSmsRouterService;
import com.shumi365.digital.core.common.annotation.OperateLog;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.domain.vo.Result;
import com.shumi365.digital.core.common.enums.CustomProtocolTypeEnum;
import com.shumi365.digital.core.common.enums.OperateLogTypeEnum;
import com.shumi365.digital.core.common.enums.SmsProductCodeEnum;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.utils.ResultUtil;
import com.shumi365.digital.partner.domain.entity.Customer;
import com.shumi365.digital.partner.service.ICustomerService;
import com.shumi365.digital.system.domain.entity.SysUserPartner;
import com.shumi365.digital.system.domain.vo.SysUserVo;
import com.shumi365.digital.system.service.ISysProductService;
import com.shumi365.digital.system.service.ISysUserPartnerService;
import com.shumi365.digital.system.service.ISysUserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import javax.validation.constraints.NotBlank;
import java.util.List;

/**
 * @author qun
 */
@Slf4j
@RestController
@Tag(name = "客户文本短信账号管理接口")
@RequestMapping("/textSms/account")
public class TextSmsAccountController {

    @Autowired
    private ISmsAccountService smsAccountService;

    @Autowired
    private ISmsAccountCmppService smsAccountCmppService;

    @Autowired
    private ISmsAccountHttpService smsAccountHttpService;

    @Autowired
    private ITextSmsRouterService textSmsRouterService;

    @Autowired
    private ICustomerService customerService;

    @Autowired
    private ISysUserService sysUserService;

    @Autowired
    private ISysUserPartnerService sysUserPartnerService;

    @Autowired
    private ISysProductService sysProductService;


    @Operation(summary = "分页查询")
    @GetMapping("/page")
    public Result<PageVo<SmsAccount>> page(SmsAccountPageQuery smsAccountPageQuery) {
        SysUserPartner sysUserPartner = sysUserPartnerService.selectByUserId(LoginUtil.getLoginUserId());
        if (null == sysUserPartner) {
            throw new MyException("客户信息不存在");
        }

        smsAccountPageQuery.setProductCode(SmsProductCodeEnum.textSms.getValue());
        smsAccountPageQuery.setCustomerId(sysUserPartner.getPartnerId());
        PageVo<SmsAccount> smsAccountPageVo = smsAccountService.listByPage(smsAccountPageQuery);
        List<SmsAccount> rows = smsAccountPageVo.getRows();
        if (!ArrayUtil.isEmpty(rows)) {
            for (SmsAccount smsAccount : rows) {
                smsAccount.setCustomerName(customerService.selectCustomerNameById(smsAccount.getCustomerId()));
                Customer customer = customerService.selectById(smsAccount.getCustomerId());
                if (null != customer) {
                    SysUserVo sysUserVo = sysUserService.selectByUserId(customer.getSalesmanId());
                    if (null != sysUserVo) {
                        smsAccount.setSalesmanName(sysUserVo.getNickname());
                    }
                }

            }
        }

        return ResultUtil.data(smsAccountPageVo);
    }

    @Operation(summary = "获取账号列表")
    @GetMapping("/list")
    public Result<List<SmsAccount>> selectList() {
        SysUserPartner sysUserPartner = sysUserPartnerService.selectByUserId(LoginUtil.getLoginUserId());
        if (null == sysUserPartner) {
            throw new MyException("客户信息不存在");
        }

        return ResultUtil.data(smsAccountService.selectListByCustomerId(sysUserPartner.getPartnerId()));
    }

    @Operation(summary = "获取信息")
    @GetMapping("/{account}")
    public Result<SmsAccount> info(@PathVariable @NotBlank String account) {
        SmsAccount smsAccount = smsAccountService.selectByAccount(account.trim());

        SysUserPartner sysUserPartner = sysUserPartnerService.selectByUserId(LoginUtil.getLoginUserId());
        if (null == sysUserPartner) {
            throw new MyException("客户信息不存在");
        }

        if (!smsAccount.getCustomerId().equals(sysUserPartner.getPartnerId())) {
            throw new MyException("当前账号不属于该客户");

        }
        if (!SmsProductCodeEnum.textSms.getValue().equals(smsAccount.getProductCode())) {
            smsAccount = null;
        }

        Customer customer = customerService.selectById(smsAccount.getCustomerId());
        if (null != customer) {
            smsAccount.setCustomerName(customer.getCustomerName());

            SysUserVo sysUserVo = sysUserService.selectByUserId(customer.getSalesmanId());
            if (null != sysUserVo) {
                smsAccount.setSalesmanName(sysUserVo.getNickname());
            }
        }
        smsAccount.setProductCodeName(sysProductService.selectProductNameByProductCode(smsAccount.getProductCode()));  sysProductService.selectProductNameByProductCode(smsAccount.getProductCode());

        return ResultUtil.data(smsAccount);
    }

    @OperateLog(name = "添加接口账号", type = OperateLogTypeEnum.INSERT)
    @Operation(summary = "添加")
    @PostMapping
    public Result<Object> add(@RequestBody @Valid SmsAccountAddDTO addDTO) {
        addDTO.setProductCode(SmsProductCodeEnum.textSms.getValue());

        SysUserPartner sysUserPartner = sysUserPartnerService.selectByUserId(LoginUtil.getLoginUserId());
        if (null == sysUserPartner) {
            throw new MyException("客户信息不存在");
        }
        addDTO.setCustomerId(sysUserPartner.getPartnerId());


        String businessType = addDTO.getBusinessType();
        TextSmsRouter textSmsRouter = textSmsRouterService.selectDefaultFlagRouterByBusinessType(businessType);
        Long routerId = null;
        if (null != textSmsRouter) {
            routerId = textSmsRouter.getId();
        }
        smsAccountService.addAccount(addDTO, routerId);

        return ResultUtil.success("添加成功");
    }

    @OperateLog(name = "修改接口账号", type = OperateLogTypeEnum.UPDATE)
    @Operation(summary = "修改")
    @PutMapping
    public Result<Object> update(@RequestBody @Valid SmsAccountUpdateDTO updateDTO) {
        SmsAccount smsAccount = smsAccountService.selectByAccount(updateDTO.getAccount());
        if (null != smsAccount && !SmsProductCodeEnum.textSms.getValue().equals(smsAccount.getProductCode())) {
            return ResultUtil.error("账号不存在");
        }
        SysUserPartner sysUserPartner = sysUserPartnerService.selectByUserId(LoginUtil.getLoginUserId());
        if (null == sysUserPartner) {
            throw new MyException("客户信息不存在");
        }
        if (!smsAccount.getCustomerId().equals(sysUserPartner.getPartnerId())) {
            throw new MyException("当前账号不属于该客户");

        }
        smsAccountService.updateAccount(updateDTO);

        return ResultUtil.success("修改成功");
    }

    @OperateLog(name = "启用接口账号", type = OperateLogTypeEnum.UPDATE)
    @Operation(summary = "启用")
    @PutMapping("/enable")
    public Result<Object> enable(@NotBlank String account) {
        SmsAccount smsAccount = smsAccountService.selectByAccount(account);
        if (null == smsAccount || !SmsProductCodeEnum.textSms.getValue().equals(smsAccount.getProductCode())) {
            return ResultUtil.error("账号不存在");
        }
        SysUserPartner sysUserPartner = sysUserPartnerService.selectByUserId(LoginUtil.getLoginUserId());
        if (null == sysUserPartner) {
            throw new MyException("客户信息不存在");
        }
        if (!smsAccount.getCustomerId().equals(sysUserPartner.getPartnerId())) {
            throw new MyException("当前账号不属于该客户");
        }
        smsAccountService.enableAccount(account);

        return ResultUtil.success("启用成功");
    }

    @OperateLog(name = "禁用接口账号", type = OperateLogTypeEnum.UPDATE)
    @Operation(summary = "禁用")
    @PutMapping("/disable")
    public Result<Object> disable(@NotBlank String account) {
        SmsAccount smsAccount = smsAccountService.selectByAccount(account);
        if (null != smsAccount && !SmsProductCodeEnum.textSms.getValue().equals(smsAccount.getProductCode())) {
            return ResultUtil.error("账号不存在");
        }
        SysUserPartner sysUserPartner = sysUserPartnerService.selectByUserId(LoginUtil.getLoginUserId());
        if (null == sysUserPartner) {
            throw new MyException("客户信息不存在");
        }
        if (!smsAccount.getCustomerId().equals(sysUserPartner.getPartnerId())) {
            throw new MyException("当前账号不属于该客户");

        }
        smsAccountService.disableAccount(account);

        return ResultUtil.success("禁用成功");
    }

    @OperateLog(name = "重置接口账号密码", type = OperateLogTypeEnum.RESET)
    @Operation(summary = "重置密码")
    @PutMapping("/resetPassword")
    public Result<Object> resetPassword(@NotBlank String account) {
        SmsAccount smsAccount = smsAccountService.selectByAccount(account);
        if (null != smsAccount && !SmsProductCodeEnum.textSms.getValue().equals(smsAccount.getProductCode())) {
            return ResultUtil.error("账号不存在");
        }
        SysUserPartner sysUserPartner = sysUserPartnerService.selectByUserId(LoginUtil.getLoginUserId());
        if (null == sysUserPartner) {
            throw new MyException("客户信息不存在");
        }
        if (!smsAccount.getCustomerId().equals(sysUserPartner.getPartnerId())) {
            throw new MyException("当前账号不属于该客户");

        }
        smsAccountService.resetAccountPassword(account);

        return ResultUtil.success("重置成功");
    }

    @Operation(summary = "获取http接口信息")
    @GetMapping("/http/{account}")
    public Result<SmsAccountHttp> infoHttp(@PathVariable @NotBlank String account) {
        account = account.trim();
        SmsAccount smsAccount = smsAccountService.selectByAccount(account);
        if (null == smsAccount) {
            return ResultUtil.error("账号不存在");
        }

        if (!CustomProtocolTypeEnum.http.getValue().equals(smsAccount.getProtocolType())) {
            return ResultUtil.error("账号不是http协议：" + smsAccount.getProtocolType());
        }
        SysUserPartner sysUserPartner = sysUserPartnerService.selectByUserId(LoginUtil.getLoginUserId());
        if (null == sysUserPartner) {
            throw new MyException("客户信息不存在");
        }
        if (!smsAccount.getCustomerId().equals(sysUserPartner.getPartnerId())) {
            throw new MyException("当前账号不属于该客户");

        }

        SmsAccountHttp smsAccountHttp = smsAccountHttpService.selectByAccount(account);

        return ResultUtil.data(smsAccountHttp);
    }

    @Operation(summary = "获取cmpp接口信息")
    @GetMapping("/cmpp/{account}")
    public Result<SmsAccountCmpp> infoCmpp(@PathVariable @NotBlank String account) {
        account = account.trim();
        SmsAccount smsAccount = smsAccountService.selectByAccount(account);
        if (null == smsAccount) {
            return ResultUtil.error("账号不存在");
        }

        if (!CustomProtocolTypeEnum.cmpp20.getValue().equals(smsAccount.getProtocolType())) {
            return ResultUtil.error("账号不是cmpp协议：" + smsAccount.getProtocolType());
        }
        SysUserPartner sysUserPartner = sysUserPartnerService.selectByUserId(LoginUtil.getLoginUserId());
        if (null == sysUserPartner) {
            throw new MyException("客户信息不存在");
        }
        if (!smsAccount.getCustomerId().equals(sysUserPartner.getPartnerId())) {
            throw new MyException("当前账号不属于该客户");

        }
        SmsAccountCmpp smsAccountCmpp = smsAccountCmppService.selectByAccount(account);

        return ResultUtil.data(smsAccountCmpp);
    }

    @OperateLog(name = "修改接口账号cmpp", type = OperateLogTypeEnum.UPDATE)
    @Operation(summary = "修改")
    @PutMapping("/cmpp")
    public Result<Object> updateCmpp(@RequestBody @Valid SmsAccountCmppUpdateDTO updateDTO) {
        SmsAccount smsAccount = smsAccountService.selectByAccount(updateDTO.getAccount());
        if (null == smsAccount) {
            return ResultUtil.error("账号不存在");
        }

        if (!CustomProtocolTypeEnum.cmpp20.getValue().equals(smsAccount.getProtocolType())) {
            return ResultUtil.error("账号不是cmpp协议：" + smsAccount.getProtocolType());
        }
        SysUserPartner sysUserPartner = sysUserPartnerService.selectByUserId(LoginUtil.getLoginUserId());
        if (null == sysUserPartner) {
            throw new MyException("客户信息不存在");
        }
        if (!smsAccount.getCustomerId().equals(sysUserPartner.getPartnerId())) {
            throw new MyException("当前账号不属于该客户");

        }

        smsAccountCmppService.updateAccountCmpp(updateDTO);

        return ResultUtil.success("修改成功");
    }

    @OperateLog(name = "修改接口账号路由配置", type = OperateLogTypeEnum.UPDATE)
    @Operation(summary = "修改")
    @PutMapping("/router")
    public Result<Object> updateRouter(@RequestBody @Valid SmsAccountRouterUpdateDTO updateDTO) {
        SmsAccount smsAccount = smsAccountService.selectByAccount(updateDTO.getAccount());
        if (null == smsAccount) {
            return ResultUtil.error("账号不存在");
        }
        SysUserPartner sysUserPartner = sysUserPartnerService.selectByUserId(LoginUtil.getLoginUserId());
        if (null == sysUserPartner) {
            throw new MyException("客户信息不存在");
        }
        if (!smsAccount.getCustomerId().equals(sysUserPartner.getPartnerId())) {
            throw new MyException("当前账号不属于该客户");

        }
        TextSmsRouter textSmsRouter = textSmsRouterService.selectById(updateDTO.getRouterId());
        if (null == textSmsRouter) {
            return ResultUtil.error("路由不存在");
        }
        smsAccountService.update(new LambdaUpdateWrapper<SmsAccount>()
                .set(SmsAccount::getRouterId, updateDTO.getRouterId())
                .eq(SmsAccount::getAccount, updateDTO.getAccount()));
        return ResultUtil.success("修改成功");
    }

}
