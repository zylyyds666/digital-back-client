package com.shumi365.digital.web.unit.product.sms.textsms.statistic.controller;

import cn.hutool.core.collection.CollUtil;
import com.shumi365.digital.auth.utils.LoginUtil;
import com.shumi365.digital.biz.sms.account.domain.entity.SmsAccount;
import com.shumi365.digital.biz.sms.account.service.ISmsAccountService;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.domain.vo.Result;
import com.shumi365.digital.core.common.domain.vo.StatisticSmsAccountOperatorVo;
import com.shumi365.digital.core.common.enums.SmsProductCodeEnum;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.utils.ResultUtil;
import com.shumi365.digital.partner.service.ICustomerService;
import com.shumi365.digital.statistics.sms.domain.entity.StatisticSmsAccountOperator;
import com.shumi365.digital.statistics.sms.domain.query.StatisticSmsAccountOperatorMonthPageQuery;
import com.shumi365.digital.statistics.sms.domain.query.StatisticSmsAccountOperatorPageQuery;
import com.shumi365.digital.statistics.sms.service.IStatisticSmsAccountOperatorService;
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
@Tag(name = "文本短信账号运营商统计管理")
@RequestMapping("/textSms/statistic/account/operator")
public class TextSmsStatisticAccountOperatorController {

    @Autowired
    private IStatisticSmsAccountOperatorService statisticSmsAccountOperatorService;

    @Autowired
    private ISmsAccountService smsAccountService;

    @Autowired
    private ICustomerService customerService;

    @Autowired
    private ISysUserPartnerService sysUserPartnerService;

    @Operation(summary = "分页查询")
    @GetMapping("/page")
    public Result<PageVo<StatisticSmsAccountOperator>> page(StatisticSmsAccountOperatorPageQuery pageQuery) {
        pageQuery.setProductType(SmsProductCodeEnum.textSms.getValue());
        SysUserPartner sysUserPartner = sysUserPartnerService.selectByUserId(LoginUtil.getLoginUserId());
        if (null == sysUserPartner) {
            throw new MyException("客户信息不存在");
        }
        pageQuery.setCustomerId(sysUserPartner.getPartnerId());

        PageVo<StatisticSmsAccountOperator> pageVo = statisticSmsAccountOperatorService.listByPage(pageQuery);
        convert(pageVo.getRows());

        return ResultUtil.data(pageVo);
    }

    @Operation(summary = "按月分页查询")
    @GetMapping("/monthPage")
    public Result<PageVo<StatisticSmsAccountOperatorVo>> monthPage(StatisticSmsAccountOperatorMonthPageQuery pageQuery) {
        pageQuery.setProductType(SmsProductCodeEnum.textSms.getValue());
        SysUserPartner sysUserPartner = sysUserPartnerService.selectByUserId(LoginUtil.getLoginUserId());
        if (null == sysUserPartner) {
            throw new MyException("客户信息不存在");
        }
        pageQuery.setCustomerId(sysUserPartner.getPartnerId());

        PageVo<StatisticSmsAccountOperatorVo> pageVo = statisticSmsAccountOperatorService.statisticSmsAccountOperatorMonthPage(pageQuery);
        convertVo(pageVo.getRows());

        return ResultUtil.data(pageVo);
    }


    public void convert(List<StatisticSmsAccountOperator> list) {
        if (CollUtil.isNotEmpty(list)) {
            list.forEach(this::convert);
        }
    }

    public void convert(StatisticSmsAccountOperator statisticSmsAccountOperator) {
        if (null == statisticSmsAccountOperator) {
            return;
        }

        SmsAccount smsAccount = smsAccountService.selectByAccount(statisticSmsAccountOperator.getAccount());
        if (null != smsAccount) {
            statisticSmsAccountOperator.setAccountName(smsAccount.getAccountName());
        }

        statisticSmsAccountOperator.setCustomerName(customerService.selectCustomerNameById(statisticSmsAccountOperator.getCustomerId()));
    }



    public void convertVo(List<StatisticSmsAccountOperatorVo> list) {
        if (CollUtil.isNotEmpty(list)) {
            list.forEach(this::convertVo);
        }
    }

    public void convertVo(StatisticSmsAccountOperatorVo statisticSmsAccountOperatorVo) {
        if (null == statisticSmsAccountOperatorVo) {
            return;
        }

        SmsAccount smsAccount = smsAccountService.selectByAccount(statisticSmsAccountOperatorVo.getAccount());
        if (null != smsAccount) {
            statisticSmsAccountOperatorVo.setAccountName(smsAccount.getAccountName());
        }

        statisticSmsAccountOperatorVo.setCustomerName(customerService.selectCustomerNameById(statisticSmsAccountOperatorVo.getCustomerId()));
    }

}
