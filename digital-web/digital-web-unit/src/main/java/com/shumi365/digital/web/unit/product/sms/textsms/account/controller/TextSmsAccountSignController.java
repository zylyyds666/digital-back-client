package com.shumi365.digital.web.unit.product.sms.textsms.account.controller;

import cn.hutool.core.collection.CollUtil;
import com.shumi365.digital.auth.utils.LoginUtil;
import com.shumi365.digital.biz.sms.register.domain.dto.SmsRegisterCustomSignAddDTO;
import com.shumi365.digital.biz.sms.register.domain.dto.SmsRegisterCustomSignUpdateDTO;
import com.shumi365.digital.biz.sms.register.domain.entity.SmsRegisterCustomQualification;
import com.shumi365.digital.biz.sms.register.domain.entity.SmsRegisterCustomSign;
import com.shumi365.digital.biz.sms.register.domain.query.SmsRegisterCustomSignPageQuery;
import com.shumi365.digital.biz.sms.register.service.ISmsRegisterCustomQualificationService;
import com.shumi365.digital.biz.sms.register.service.ISmsRegisterCustomSignService;
import com.shumi365.digital.core.common.annotation.OperateLog;
import com.shumi365.digital.core.common.domain.vo.PageVo;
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
import javax.validation.constraints.NotNull;
import java.util.List;

/**
 * @author qun
 */
@Slf4j
@RestController
@Tag(name = "客户文本短信账号签名管理接口")
@RequestMapping("/textSms/account/sign")
public class TextSmsAccountSignController {

    @Autowired
    private ISmsRegisterCustomSignService smsRegisterCustomSignService;

    @Autowired
    private ISysUserPartnerService sysUserPartnerService;

    @Autowired
    private ISmsRegisterCustomQualificationService smsRegisterCustomQualificationService;

    @Operation(summary = "分页查询")
    @GetMapping("/page")
    public Result<PageVo<SmsRegisterCustomSign>> page(SmsRegisterCustomSignPageQuery pageQuery) {
        SysUserPartner sysUserPartner = sysUserPartnerService.selectByUserId(LoginUtil.getLoginUserId());
        if (null == sysUserPartner) {
            throw new MyException("客户信息不存在");
        }
        pageQuery.setCustomerId(sysUserPartner.getPartnerId());
        PageVo<SmsRegisterCustomSign> smsRegisterCustomSignPageVo = smsRegisterCustomSignService.listByPage(pageQuery);
        convertDict(smsRegisterCustomSignPageVo.getRows());
        return ResultUtil.data(smsRegisterCustomSignPageVo);
    }

    @Operation(summary = "获取签名集合")
    @GetMapping("/list")
    public Result<List<SmsRegisterCustomSign>> selectList(SmsRegisterCustomSignPageQuery pageQuery) {
        SysUserPartner sysUserPartner = sysUserPartnerService.selectByUserId(LoginUtil.getLoginUserId());
        if (null == sysUserPartner) {
            throw new MyException("客户信息不存在");
        }
        pageQuery.setCustomerId(sysUserPartner.getPartnerId());

        return ResultUtil.data(smsRegisterCustomSignService.selectSmsRegisterCustomSignList(pageQuery));
    }

    @Operation(summary = "获取")
    @GetMapping("/{id}")
    public Result<SmsRegisterCustomSign> info(@PathVariable @NotNull Long id) {
        SmsRegisterCustomSign smsAccountSign = smsRegisterCustomSignService.selectById(id);

        return ResultUtil.data(smsAccountSign);
    }

    @OperateLog(name="添加短信账号签名", type=OperateLogTypeEnum.INSERT)
    @Operation(summary = "添加")
    @PostMapping
    public Result<Object> add(@RequestBody @Valid SmsRegisterCustomSignAddDTO addDTO) {
        smsRegisterCustomSignService.addSmsAccountSign(addDTO);

        return ResultUtil.success("添加成功");
    }

    @OperateLog(name="修改短信账号签名", type=OperateLogTypeEnum.UPDATE)
    @Operation(summary = "修改")
    @PutMapping
    public Result<Object> add(@RequestBody @Valid SmsRegisterCustomSignUpdateDTO updateDTO) {
        smsRegisterCustomSignService.updateSmsAccountSign(updateDTO);

        return ResultUtil.success("修改成功");
    }

    @OperateLog(name="删除短信账号签名", type=OperateLogTypeEnum.DELETE)
    @Operation(summary = "删除")
    @DeleteMapping("/{ids}")
    public Result<Object> delByIds(@PathVariable @NotNull Long[] ids) {
        smsRegisterCustomSignService.deleteSmsAccountSign(ids);

        return ResultUtil.success("删除成功");
    }

    public void convertDict(List<SmsRegisterCustomSign> list) {
        if (CollUtil.isNotEmpty(list)) {
            list.stream().forEach((SmsRegisterCustomSign smsRegisterCustomSign) -> {
                convertDict(smsRegisterCustomSign);
            });
        }
    }

    public void convertDict(SmsRegisterCustomSign smsRegisterCustomSign ) {
        if (null == smsRegisterCustomSign) {
            return;
        }
        SmsRegisterCustomQualification smsRegisterCustomQualification = smsRegisterCustomQualificationService.selectById(smsRegisterCustomSign.getQualificationId());
        if (null !=smsRegisterCustomQualification){
            smsRegisterCustomSign.setCompanyName(smsRegisterCustomQualification.getCompanyName());
        }


    }

}
