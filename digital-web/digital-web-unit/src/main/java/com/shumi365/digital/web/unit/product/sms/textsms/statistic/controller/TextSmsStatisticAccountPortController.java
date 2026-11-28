package com.shumi365.digital.web.unit.product.sms.textsms.statistic.controller;

import cn.hutool.core.collection.CollUtil;
import com.shumi365.digital.auth.utils.LoginUtil;
import com.shumi365.digital.biz.sms.account.domain.entity.SmsAccount;
import com.shumi365.digital.biz.sms.account.service.ISmsAccountService;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.domain.vo.Result;
import com.shumi365.digital.core.common.domain.vo.StatisticSmsAccountPortVo;
import com.shumi365.digital.core.common.enums.SmsProductCodeEnum;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.utils.ResultUtil;
import com.shumi365.digital.partner.service.ICustomerService;
import com.shumi365.digital.statistics.sms.domain.entity.StatisticSmsAccountPort;
import com.shumi365.digital.statistics.sms.domain.query.StatisticSmsAccountPortMonthPageQuery;
import com.shumi365.digital.statistics.sms.domain.query.StatisticSmsAccountPortPageQuery;
import com.shumi365.digital.statistics.sms.service.IStatisticSmsAccountPortService;
import com.shumi365.digital.system.domain.entity.SysUserPartner;
import com.shumi365.digital.system.service.ISysUserPartnerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @author qun
 */
@Slf4j
@RestController
@Tag(name = "文本短信账号端口统计管理")
@RequestMapping("/textSms/statistic/account/port")
public class TextSmsStatisticAccountPortController {

    @Autowired
    private IStatisticSmsAccountPortService statisticSmsAccountPortService;

    @Autowired
    private ISmsAccountService smsAccountService;

    @Autowired
    private ICustomerService customerService;

    @Autowired
    private ISysUserPartnerService sysUserPartnerService;

    @Operation(summary = "分页查询")
    @GetMapping("/page")
    public Result<PageVo<StatisticSmsAccountPort>> page(StatisticSmsAccountPortPageQuery pageQuery) {
        pageQuery.setProductType(SmsProductCodeEnum.textSms.getValue());
        SysUserPartner sysUserPartner = sysUserPartnerService.selectByUserId(LoginUtil.getLoginUserId());
        if (null == sysUserPartner) {
            throw new MyException("客户信息不存在");
        }
        pageQuery.setCustomerId(sysUserPartner.getPartnerId());

        PageVo<StatisticSmsAccountPort> pageVo = statisticSmsAccountPortService.listByPage(pageQuery);
        convert(pageVo.getRows());

        return ResultUtil.data(pageVo);
    }

    @Operation(summary = "按月分页查询")
    @GetMapping("/monthPage")
    public Result<PageVo<StatisticSmsAccountPortVo>> monthPage(StatisticSmsAccountPortMonthPageQuery pageQuery) {
        pageQuery.setProductType(SmsProductCodeEnum.textSms.getValue());
        SysUserPartner sysUserPartner = sysUserPartnerService.selectByUserId(LoginUtil.getLoginUserId());
        if (null == sysUserPartner) {
            throw new MyException("客户信息不存在");
        }
        pageQuery.setCustomerId(sysUserPartner.getPartnerId());

        PageVo<StatisticSmsAccountPortVo> pageVo = statisticSmsAccountPortService.statisticSmsAccountPortMonthPage(pageQuery);
        convertVo(pageVo.getRows());

        return ResultUtil.data(pageVo);
    }


    public void convert(List<StatisticSmsAccountPort> list) {
        if (CollUtil.isNotEmpty(list)) {
            list.forEach(this::convert);
        }
    }

    public void convert(StatisticSmsAccountPort statisticSmsAccountPort) {
        if (null == statisticSmsAccountPort) {
            return;
        }

        SmsAccount smsAccount = smsAccountService.selectByAccount(statisticSmsAccountPort.getAccount());
        if (null != smsAccount) {
            statisticSmsAccountPort.setAccountName(smsAccount.getAccountName());
        }

        statisticSmsAccountPort.setCustomerName(customerService.selectCustomerNameById(statisticSmsAccountPort.getCustomerId()));
    }



    public void convertVo(List<StatisticSmsAccountPortVo> list) {
        if (CollUtil.isNotEmpty(list)) {
            list.forEach(this::convertVo);
        }
    }

    public void convertVo(StatisticSmsAccountPortVo statisticSmsAccountPortVo) {
        if (null == statisticSmsAccountPortVo) {
            return;
        }

        SmsAccount smsAccount = smsAccountService.selectByAccount(statisticSmsAccountPortVo.getAccount());
        if (null != smsAccount) {
            statisticSmsAccountPortVo.setAccountName(smsAccount.getAccountName());
        }

        statisticSmsAccountPortVo.setCustomerName(customerService.selectCustomerNameById(statisticSmsAccountPortVo.getCustomerId()));
    }
}
