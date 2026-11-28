package com.shumi365.digital.web.unit.product.sms.textsms.statistic.controller;

import cn.hutool.core.collection.CollUtil;
import com.shumi365.digital.auth.utils.LoginUtil;
import com.shumi365.digital.biz.sms.account.domain.entity.SmsAccount;
import com.shumi365.digital.biz.sms.account.service.ISmsAccountService;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.domain.vo.Result;
import com.shumi365.digital.core.common.domain.vo.StatisticDateChartsVo;
import com.shumi365.digital.core.common.domain.vo.StatisticSmsAccountVo;
import com.shumi365.digital.core.common.enums.SmsProductCodeEnum;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.utils.ResultUtil;
import com.shumi365.digital.partner.service.ICustomerService;
import com.shumi365.digital.statistics.sms.domain.entity.StatisticSmsAccount;
import com.shumi365.digital.statistics.sms.domain.query.StatisticSmsAccountMonthPageQuery;
import com.shumi365.digital.statistics.sms.domain.query.StatisticSmsAccountPageQuery;
import com.shumi365.digital.statistics.sms.domain.query.StatisticSmsAccountQuery;
import com.shumi365.digital.statistics.sms.service.IStatisticSmsAccountService;
import com.shumi365.digital.system.domain.entity.SysUserPartner;
import com.shumi365.digital.system.service.ISysUserPartnerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author qun
 */
@Slf4j
@RestController
@Tag(name = "文本短信账号统计管理")
@RequestMapping("/textSms/statistic/account")
public class TextSmsStatisticAccountController {

    @Autowired
    private IStatisticSmsAccountService statisticSmsAccountService;

    @Autowired
    private ISmsAccountService smsAccountService;

    @Autowired
    private ICustomerService customerService;

    @Autowired
    private ISysUserPartnerService sysUserPartnerService;

    @Operation(summary = "分页查询")
    @GetMapping("/page")
    public Result<PageVo<StatisticSmsAccount>> page(StatisticSmsAccountPageQuery pageQuery) {
        pageQuery.setProductType(SmsProductCodeEnum.textSms.getValue());
        // 检验参数
        pageQuery.validate();

        SysUserPartner sysUserPartner = sysUserPartnerService.selectByUserId(LoginUtil.getLoginUserId());
        if (null == sysUserPartner) {
            throw new MyException("客户信息不存在");
        }
        pageQuery.setCustomerId(sysUserPartner.getPartnerId());

        PageVo<StatisticSmsAccount> pageVo = statisticSmsAccountService.listByPage(pageQuery);
        convert(pageVo.getRows());

        return ResultUtil.data(pageVo);
    }

    @Operation(summary = "分页查询")
    @GetMapping("/monthPage")
    public Result<PageVo<StatisticSmsAccountVo>> monthPage(StatisticSmsAccountMonthPageQuery pageQuery) {
        pageQuery.setProductType(SmsProductCodeEnum.textSms.getValue());
        // 检验参数
        pageQuery.validate();

        SysUserPartner sysUserPartner = sysUserPartnerService.selectByUserId(LoginUtil.getLoginUserId());
        if (null == sysUserPartner) {
            throw new MyException("客户信息不存在");
        }
        pageQuery.setCustomerId(sysUserPartner.getPartnerId());

        PageVo<StatisticSmsAccountVo> pageVo = statisticSmsAccountService.statisticSmsAccountMonthPage(pageQuery);
        convertVo(pageVo.getRows());

        return ResultUtil.data(pageVo);
    }


    @Operation(summary = "图表查询")
    @PostMapping("/charts")
    public Result<StatisticDateChartsVo> charts(@RequestBody StatisticSmsAccountQuery query) {
        query.setProductType(SmsProductCodeEnum.textSms.getValue());
        // 检验参数
        query.validate();

        SysUserPartner sysUserPartner = sysUserPartnerService.selectByUserId(LoginUtil.getLoginUserId());
        if (null == sysUserPartner) {
            throw new MyException("客户信息不存在");
        }
        query.setCustomerId(sysUserPartner.getPartnerId());

        StatisticDateChartsVo statisticDateChartsVo = statisticSmsAccountService.chartsSmsStatisticAccount(query);

        return ResultUtil.data(statisticDateChartsVo);
    }

    @Operation(summary = "图表查询")
    @PostMapping("/chartsByMonth")
    public Result<StatisticDateChartsVo> chartsByMonth(@RequestBody StatisticSmsAccountQuery query) {
        query.setProductType(SmsProductCodeEnum.textSms.getValue());
        // 检验参数
        query.validate();

        SysUserPartner sysUserPartner = sysUserPartnerService.selectByUserId(LoginUtil.getLoginUserId());
        if (null == sysUserPartner) {
            throw new MyException("客户信息不存在");
        }
        query.setCustomerId(sysUserPartner.getPartnerId());

        StatisticDateChartsVo statisticDateChartsVo = statisticSmsAccountService.chartsSmsStatisticAccountByMonth(query);

        return ResultUtil.data(statisticDateChartsVo);
    }

    public void convert(List<StatisticSmsAccount> list) {
        if (CollUtil.isNotEmpty(list)) {
            list.forEach(this::convert);
        }
    }

    public void convert(StatisticSmsAccount statisticSmsAccount) {
        if (null == statisticSmsAccount) {
            return;
        }

        SmsAccount smsAccount = smsAccountService.selectByAccount(statisticSmsAccount.getAccount());
        if (null != smsAccount) {
            statisticSmsAccount.setAccountName(smsAccount.getAccountName());
        }

        statisticSmsAccount.setCustomerName(customerService.selectCustomerNameById(statisticSmsAccount.getCustomerId()));
    }



    public void convertVo(List<StatisticSmsAccountVo> list) {
        if (CollUtil.isNotEmpty(list)) {
            list.forEach(this::convertVo);
        }
    }

    public void convertVo(StatisticSmsAccountVo statisticSmsAccountVo) {
        if (null == statisticSmsAccountVo) {
            return;
        }

        SmsAccount smsAccount = smsAccountService.selectByAccount(statisticSmsAccountVo.getAccount());
        if (null != smsAccount) {
            statisticSmsAccountVo.setAccountName(smsAccount.getAccountName());
        }

        statisticSmsAccountVo.setCustomerName(customerService.selectCustomerNameById(statisticSmsAccountVo.getCustomerId()));
    }
}
