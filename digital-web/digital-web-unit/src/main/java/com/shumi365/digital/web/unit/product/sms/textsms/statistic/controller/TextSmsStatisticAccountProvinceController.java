package com.shumi365.digital.web.unit.product.sms.textsms.statistic.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.auth.utils.LoginUtil;
import com.shumi365.digital.biz.sms.account.domain.entity.SmsAccount;
import com.shumi365.digital.biz.sms.account.service.ISmsAccountService;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.domain.vo.Result;
import com.shumi365.digital.core.common.domain.vo.StatisticSmsAccountProvinceVo;
import com.shumi365.digital.core.common.enums.SmsProductCodeEnum;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.utils.ResultUtil;
import com.shumi365.digital.partner.service.ICustomerService;
import com.shumi365.digital.statistics.sms.domain.entity.StatisticSmsAccountProvince;
import com.shumi365.digital.statistics.sms.domain.query.StatisticSmsAccountProvinceMonthPageQuery;
import com.shumi365.digital.statistics.sms.domain.query.StatisticSmsAccountProvincePageQuery;
import com.shumi365.digital.statistics.sms.service.IStatisticSmsAccountProvinceService;
import com.shumi365.digital.system.domain.entity.SysUserPartner;
import com.shumi365.digital.system.service.ISysAreaService;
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
@Tag(name = "文本短信账号省份统计管理")
@RequestMapping("/textSms/statistic/account/province")
public class TextSmsStatisticAccountProvinceController {

    @Autowired
    private IStatisticSmsAccountProvinceService statisticSmsAccountProvinceService;

    @Autowired
    private ISysAreaService sysAreaService;

    @Autowired
    private ISmsAccountService smsAccountService;

    @Autowired
    private ICustomerService customerService;

    @Autowired
    private ISysUserPartnerService sysUserPartnerService;

    @Operation(summary = "分页查询")
    @GetMapping("/page")
    public Result<PageVo<StatisticSmsAccountProvince>> page(StatisticSmsAccountProvincePageQuery pageQuery) {
        pageQuery.setProductType(SmsProductCodeEnum.textSms.getValue());

        SysUserPartner sysUserPartner = sysUserPartnerService.selectByUserId(LoginUtil.getLoginUserId());
        if (null == sysUserPartner) {
            throw new MyException("客户信息不存在");
        }
        pageQuery.setCustomerId(sysUserPartner.getPartnerId());

        PageVo<StatisticSmsAccountProvince> pageVo = statisticSmsAccountProvinceService.listByPage(pageQuery);
        convert(pageVo.getRows());

        return ResultUtil.data(pageVo);
    }

    @Operation(summary = "分页查询按月统计")
    @GetMapping("/monthPage")
    public Result<PageVo<StatisticSmsAccountProvinceVo>> monthPage(StatisticSmsAccountProvinceMonthPageQuery pageQuery) {
        pageQuery.setProductType(SmsProductCodeEnum.textSms.getValue());

        SysUserPartner sysUserPartner = sysUserPartnerService.selectByUserId(LoginUtil.getLoginUserId());
        if (null == sysUserPartner) {
            throw new MyException("客户信息不存在");
        }
        pageQuery.setCustomerId(sysUserPartner.getPartnerId());

        PageVo<StatisticSmsAccountProvinceVo> pageVo = statisticSmsAccountProvinceService.statisticSmsAccountProvinceMonthPage(pageQuery);
        convertVo(pageVo.getRows());

        return ResultUtil.data(pageVo);
    }


    public void convert(List<StatisticSmsAccountProvince> list) {
        if (CollUtil.isNotEmpty(list)) {
            list.forEach(this::convert);
        }
    }

    public void convert(StatisticSmsAccountProvince statisticSmsAccountProvince) {
        if (null == statisticSmsAccountProvince) {
            return;
        }

        SmsAccount smsAccount = smsAccountService.selectByAccount(statisticSmsAccountProvince.getAccount());
        if (null != smsAccount) {
            statisticSmsAccountProvince.setAccountName(smsAccount.getAccountName());
        }

        statisticSmsAccountProvince.setCustomerName(customerService.selectCustomerNameById(statisticSmsAccountProvince.getCustomerId()));

        String valueByAreaCode = "";
        String areaCode = statisticSmsAccountProvince.getProvinceCode();

        String[] areaArray = areaCode.split(",");
        for (String area : areaArray) {
            String data = sysAreaService.selectValueByAreaCode(area);
            if (StrUtil.isNotBlank(data)) {
                valueByAreaCode = valueByAreaCode + "," + data;
            }
        }
        if (StrUtil.isNotBlank(valueByAreaCode)) {
            valueByAreaCode = StrUtil.removePrefix(valueByAreaCode, ",");
            statisticSmsAccountProvince.setProvinceCodeName(valueByAreaCode);
        }
    }

    public void convertVo(List<StatisticSmsAccountProvinceVo> list) {
        if (CollUtil.isNotEmpty(list)) {
            list.forEach(this::convertVo);
        }
    }

    private void convertVo(StatisticSmsAccountProvinceVo statisticSmsAccountProvinceVo) {
        if (null == statisticSmsAccountProvinceVo) {
            return ;
        }

        SmsAccount smsAccount = smsAccountService.selectByAccount(statisticSmsAccountProvinceVo.getAccount());
        if (null != smsAccount) {
            statisticSmsAccountProvinceVo.setAccountName(smsAccount.getAccountName());
        }

        statisticSmsAccountProvinceVo.setCustomerName(customerService.selectCustomerNameById(statisticSmsAccountProvinceVo.getCustomerId()));


        String valueByAreaCode = "";
        String areaCode = statisticSmsAccountProvinceVo.getProvinceCode();

        String[] areaArray = areaCode.split(",");
        for (String area : areaArray) {
            String data = sysAreaService.selectValueByAreaCode(area);
            if (StrUtil.isNotBlank(data)) {
                valueByAreaCode = valueByAreaCode + "," + data;
            }
        }
        if (StrUtil.isNotBlank(valueByAreaCode)) {
            valueByAreaCode = StrUtil.removePrefix(valueByAreaCode, ",");
            statisticSmsAccountProvinceVo.setProvinceCodeName(valueByAreaCode);
        }
    }
}
