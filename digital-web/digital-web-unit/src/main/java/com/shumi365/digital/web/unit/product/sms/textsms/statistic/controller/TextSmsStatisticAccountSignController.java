package com.shumi365.digital.web.unit.product.sms.textsms.statistic.controller;

import cn.hutool.core.collection.CollUtil;
import com.shumi365.digital.auth.utils.LoginUtil;
import com.shumi365.digital.biz.sms.account.domain.entity.SmsAccount;
import com.shumi365.digital.biz.sms.account.service.ISmsAccountService;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.domain.vo.Result;
import com.shumi365.digital.core.common.domain.vo.StatisticSmsAccountSignVo;
import com.shumi365.digital.core.common.enums.SmsProductCodeEnum;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.utils.ResultUtil;
import com.shumi365.digital.partner.service.ICustomerService;
import com.shumi365.digital.statistics.sms.domain.entity.StatisticSmsAccountSign;
import com.shumi365.digital.statistics.sms.domain.query.StatisticSmsAccountSignMonthPageQuery;
import com.shumi365.digital.statistics.sms.domain.query.StatisticSmsAccountSignPageQuery;
import com.shumi365.digital.statistics.sms.service.IStatisticSmsAccountSignService;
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
@Tag(name = "文本短信账号签名统计管理")
@RequestMapping("/textSms/statistic/account/sign")
public class TextSmsStatisticAccountSignController {

    @Autowired
    private IStatisticSmsAccountSignService statisticSmsAccountSignService;

    @Autowired
    private ISmsAccountService smsAccountService;

    @Autowired
    private ICustomerService customerService;

    @Autowired
    private ISysUserPartnerService sysUserPartnerService;

    @Operation(summary = "分页查询")
    @GetMapping("/page")
    public Result<PageVo<StatisticSmsAccountSign>> page(StatisticSmsAccountSignPageQuery pageQuery) {
        pageQuery.setProductType(SmsProductCodeEnum.textSms.getValue());

        SysUserPartner sysUserPartner = sysUserPartnerService.selectByUserId(LoginUtil.getLoginUserId());
        if (null == sysUserPartner) {
            throw new MyException("客户信息不存在");
        }
        pageQuery.setCustomerId(sysUserPartner.getPartnerId());

        PageVo<StatisticSmsAccountSign> pageVo = statisticSmsAccountSignService.listByPage(pageQuery);
        convert(pageVo.getRows());

        return ResultUtil.data(pageVo);
    }

    @Operation(summary = "分页查询按月统计")
    @GetMapping("/monthPage")
    public Result<PageVo<StatisticSmsAccountSignVo>> monthPage(StatisticSmsAccountSignMonthPageQuery pageQuery) {
        pageQuery.setProductType(SmsProductCodeEnum.textSms.getValue());

        SysUserPartner sysUserPartner = sysUserPartnerService.selectByUserId(LoginUtil.getLoginUserId());
        if (null == sysUserPartner) {
            throw new MyException("客户信息不存在");
        }
        pageQuery.setCustomerId(sysUserPartner.getPartnerId());

        PageVo<StatisticSmsAccountSignVo> pageVo = statisticSmsAccountSignService.statisticSmsAccountSignMonthPage(pageQuery);
        convertVo(pageVo.getRows());

        return ResultUtil.data(pageVo);
    }


    public void convert(List<StatisticSmsAccountSign> list) {
        if (CollUtil.isNotEmpty(list)) {
            list.forEach(this::convert);
        }
    }

    public void convert(StatisticSmsAccountSign statisticSmsAccountSign) {
        if (null == statisticSmsAccountSign) {
            return;
        }

        SmsAccount smsAccount = smsAccountService.selectByAccount(statisticSmsAccountSign.getAccount());
        if (null != smsAccount) {
            statisticSmsAccountSign.setAccountName(smsAccount.getAccountName());
        }

        statisticSmsAccountSign.setCustomerName(customerService.selectCustomerNameById(statisticSmsAccountSign.getCustomerId()));
    }



    public void convertVo(List<StatisticSmsAccountSignVo> list) {
        if (CollUtil.isNotEmpty(list)) {
            list.forEach(this::convertVo);
        }
    }

    public void convertVo(StatisticSmsAccountSignVo statisticSmsAccountSignVo) {
        if (null == statisticSmsAccountSignVo) {
            return;
        }

        SmsAccount smsAccount = smsAccountService.selectByAccount(statisticSmsAccountSignVo.getAccount());
        if (null != smsAccount) {
            statisticSmsAccountSignVo.setAccountName(smsAccount.getAccountName());
        }

        statisticSmsAccountSignVo.setCustomerName(customerService.selectCustomerNameById(statisticSmsAccountSignVo.getCustomerId()));
    }
}
