package com.shumi365.digital.web.unit.index.controller;

import cn.hutool.core.date.DateUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.auth.utils.LoginUtil;
import com.shumi365.digital.biz.sms.account.domain.entity.SmsAccount;
import com.shumi365.digital.biz.sms.account.service.ISmsAccountService;
import com.shumi365.digital.biz.sms.register.domain.entity.SmsRegisterCustomSign;
import com.shumi365.digital.biz.sms.register.domain.entity.SmsRegisterCustomTemplate;
import com.shumi365.digital.biz.sms.register.service.ISmsRegisterCustomSignService;
import com.shumi365.digital.biz.sms.register.service.ISmsRegisterCustomTemplateService;
import com.shumi365.digital.core.common.domain.query.CommonCompareCountQuery;
import com.shumi365.digital.core.common.domain.vo.CommonCompareCountVo;
import com.shumi365.digital.core.common.domain.vo.Result;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.utils.ResultUtil;
import com.shumi365.digital.statistics.sms.domain.query.StatisticSmsAccountQuery;

import com.shumi365.digital.statistics.sms.domain.vo.SubmissionStatisticVO;
import com.shumi365.digital.statistics.sms.service.IStatisticSmsAccountService;
import com.shumi365.digital.system.domain.entity.SysUserPartner;
import com.shumi365.digital.system.service.ISysUserPartnerService;
import com.shumi365.digital.web.unit.index.domain.vo.UnitCompareCountVo;
import com.shumi365.digital.web.unit.index.domain.vo.SmsProductOverviewVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;

@Slf4j
@RestController
@Tag(name = "单位端首页接口")
@RequestMapping("/unitIndex")
public class IndexController {

    @Autowired
    private IStatisticSmsAccountService statisticSmsAccountService;

    @Autowired
    private ISysUserPartnerService sysUserPartnerService;

    @Autowired
    private ISmsAccountService smsAccountService;

    @Autowired
    private ISmsRegisterCustomSignService smsRegisterCustomSignService;

    @Autowired
    private ISmsRegisterCustomTemplateService smsRegisterCustomTemplateService;

    @Operation(summary = "客户提交概览")
    @GetMapping("/customSubmissionOverview")
    public Result<UnitCompareCountVo> customSubmissionOverview(CommonCompareCountQuery pageQuery) {
        pageQuery.validate();
        Date startDate = DateUtil.beginOfDay(pageQuery.getStartDate());
        Date endDate = DateUtil.endOfDay(pageQuery.getEndDate());
        Date startDateCompare = DateUtil.beginOfDay(pageQuery.getStartDateCompare());
        Date endDateCompare = DateUtil.endOfDay(pageQuery.getEndDateCompare());

        SysUserPartner sysUserPartner = sysUserPartnerService.selectByUserId(LoginUtil.getLoginUserId());
        if (null == sysUserPartner) {
            throw new MyException("客户信息不存在");
        }


        UnitCompareCountVo indexCompareCountVo = new UnitCompareCountVo();

        StatisticSmsAccountQuery statisticSmsAccountQuery = new StatisticSmsAccountQuery();
        statisticSmsAccountQuery.setQueryStartDate(startDate);
        statisticSmsAccountQuery.setQueryEndDate(endDate);
        statisticSmsAccountQuery.setCustomerId(sysUserPartner.getPartnerId());
        SubmissionStatisticVO submissionStatisticVO = statisticSmsAccountService.accountSubmissionStatistic(statisticSmsAccountQuery);
        long submitCounter = submissionStatisticVO.getSubmitCounter();
        long failCounter = submissionStatisticVO.getFailCounter();
        long successCounter = submissionStatisticVO.getSuccessCounter();
        long unknownCounter = submissionStatisticVO.getUnknownCounter();

        statisticSmsAccountQuery.setQueryStartDate(startDateCompare);
        statisticSmsAccountQuery.setQueryEndDate(endDateCompare);
        SubmissionStatisticVO submissionStatisticCompareVO = statisticSmsAccountService.accountSubmissionStatistic(statisticSmsAccountQuery);
        long submitCounterCompare = submissionStatisticCompareVO.getSubmitCounter();
        long failCounterCompare = submissionStatisticCompareVO.getFailCounter();
        long successCounterCompare = submissionStatisticCompareVO.getSuccessCounter();
        long unknownCounterCompare = submissionStatisticCompareVO.getUnknownCounter();

        //提交数
        CommonCompareCountVo zts = new CommonCompareCountVo();
        zts.setCount(submitCounter);
        zts.setCountCompare(submitCounterCompare);

        zts.setJudge(submitCounter == submitCounterCompare ? 0 : (submitCounter < submitCounterCompare ? 1 : 2));
        zts.setPercentage(changePercentage(submitCounter, submitCounterCompare));

        //成功数
        CommonCompareCountVo cgs = new CommonCompareCountVo();
        cgs.setCount(successCounter);
        cgs.setCountCompare(successCounterCompare);
        cgs.setJudge(successCounter == successCounterCompare ? 0 : (successCounter < successCounterCompare ? 1 : 2));
        cgs.setPercentage(changePercentage(successCounter, successCounterCompare));


        //失败数
        CommonCompareCountVo sbs = new CommonCompareCountVo();
        sbs.setCount(failCounter);
        sbs.setCountCompare(failCounterCompare);
        sbs.setJudge(failCounter == failCounterCompare ? 0 : (failCounter < failCounterCompare ? 1 : 2));
        sbs.setPercentage(changePercentage(failCounter, failCounterCompare));

        //未知数
        CommonCompareCountVo wzs = new CommonCompareCountVo();
        wzs.setCount(unknownCounter);
        wzs.setCountCompare(unknownCounterCompare);
        wzs.setJudge(unknownCounter == unknownCounterCompare ? 0 : (unknownCounter < unknownCounterCompare ? 1 : 2));
        wzs.setPercentage(changePercentage(unknownCounter, unknownCounterCompare));


        indexCompareCountVo.setZts(zts);
        indexCompareCountVo.setCgs(cgs);
        indexCompareCountVo.setSbs(sbs);
        indexCompareCountVo.setWzs(wzs);

        return ResultUtil.data(indexCompareCountVo);

    }

    @Operation(summary = "获取产品概览统计")
    @GetMapping("/smsProductOverview")
    public Result<SmsProductOverviewVO> smsProductOverview() {
        SysUserPartner partner = sysUserPartnerService.selectByUserId(LoginUtil.getLoginUserId());
        SmsProductOverviewVO smsProductOverviewVO = new SmsProductOverviewVO();
        if (null == partner) {
            throw new MyException("客户信息不存在");
        }
        smsProductOverviewVO.setAccountCount(smsAccountService.count(new LambdaQueryWrapper<SmsAccount>().eq(SmsAccount::getCustomerId, partner.getPartnerId())));
        smsProductOverviewVO.setSignCount(smsRegisterCustomSignService.count(new LambdaQueryWrapper<SmsRegisterCustomSign>().eq(SmsRegisterCustomSign::getCustomerId, partner.getPartnerId())));
        smsProductOverviewVO.setTemplateCount(smsRegisterCustomTemplateService.count(new LambdaQueryWrapper<SmsRegisterCustomTemplate>().eq(SmsRegisterCustomTemplate::getCustomerId, partner.getPartnerId())));

        return ResultUtil.data(smsProductOverviewVO);
    }

    public String changePercentage(long count, long countCompare) {
        double changePercentage;
        if (countCompare == 0) {
            // 基准值为0时，根据业务需求返回自定义结果
            if (count == 0) {
                return "0.00%"; // 无变化
            } else {
                return "100%"; // 或 "新增100%" 等业务定义文案
            }
        }
        // 核心公式：(当前值 - 基准值) / 基准值 * 100
        changePercentage = ((double) (count - countCompare) / countCompare) * 100;


// 格式化字符串，保留2位小数，例如 "27.15%"
        String percentageStr = String.format("%.2f%%", changePercentage);
        return percentageStr;
    }

}
