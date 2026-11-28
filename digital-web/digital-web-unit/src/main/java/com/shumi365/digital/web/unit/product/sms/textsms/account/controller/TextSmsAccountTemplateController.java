package com.shumi365.digital.web.unit.product.sms.textsms.account.controller;

import cn.dev33.satoken.annotation.SaCheckPermission;
import cn.hutool.core.util.ArrayUtil;
import com.shumi365.digital.auth.utils.LoginUtil;
import com.shumi365.digital.biz.sms.register.domain.dto.SmsRegisterCustomTemplateAddDTO;
import com.shumi365.digital.biz.sms.register.domain.dto.SmsRegisterCustomTemplateUpdateDTO;
import com.shumi365.digital.biz.sms.register.domain.entity.SmsRegisterCustomSign;
import com.shumi365.digital.biz.sms.register.domain.entity.SmsRegisterCustomTemplate;
import com.shumi365.digital.biz.sms.register.domain.query.SmsRegisterCustomTemplatePageQuery;
import com.shumi365.digital.biz.sms.register.service.ISmsRegisterCustomSignService;
import com.shumi365.digital.biz.sms.register.service.ISmsRegisterCustomTemplateService;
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
@Tag(name = "客户文本短信账号模板管理接口")
@RequestMapping("/textSms/account/template")
public class TextSmsAccountTemplateController {

    @Autowired
    private ISmsRegisterCustomTemplateService smsRegisterCustomTemplateService;

    @Autowired
    private ISysUserPartnerService sysUserPartnerService;

    @Autowired
    private ISmsRegisterCustomSignService smsRegisterCustomSignService;

    @Operation(summary = "分页查询")
    @GetMapping("/page")
    public Result<PageVo<SmsRegisterCustomTemplate>> page(SmsRegisterCustomTemplatePageQuery pageQuery) {
        SysUserPartner sysUserPartner = sysUserPartnerService.selectByUserId(LoginUtil.getLoginUserId());
        if (null == sysUserPartner) {
            throw new MyException("客户信息不存在");
        }
        pageQuery.setCustomerId(sysUserPartner.getPartnerId());

        PageVo<SmsRegisterCustomTemplate> smsRegisterCustomTemplatePageVo = smsRegisterCustomTemplateService.listByPage(pageQuery);
        List<SmsRegisterCustomTemplate> rows = smsRegisterCustomTemplatePageVo.getRows();
        if (!ArrayUtil.isEmpty(rows)) {
            for (SmsRegisterCustomTemplate smsRegisterCustomTemplate : rows) {
                SmsRegisterCustomSign smsRegisterCustomSign = smsRegisterCustomSignService.selectById(smsRegisterCustomTemplate.getSignId());
                if (null != smsRegisterCustomSign) {
                    smsRegisterCustomTemplate.setSignName(smsRegisterCustomSign.getSignName());
                }
            }

        }

        return ResultUtil.data(smsRegisterCustomTemplatePageVo);
    }

    @Operation(summary = "获取")
    @GetMapping("/{id}")
    public Result<SmsRegisterCustomTemplate> info(@PathVariable @NotNull Long id) {
        SmsRegisterCustomTemplate smsAccountTemplate = smsRegisterCustomTemplateService.selectById(id);

        return ResultUtil.data(smsAccountTemplate);
    }

    @OperateLog(name = "添加短信账号模板", type = OperateLogTypeEnum.INSERT)
    @Operation(summary = "添加")
    @PostMapping
    public Result<Object> add(@RequestBody @Valid SmsRegisterCustomTemplateAddDTO addDTO) {
        smsRegisterCustomTemplateService.addSmsAccountTemplate(addDTO);

        return ResultUtil.success("添加成功");
    }

    @OperateLog(name = "修改短信账号模板", type = OperateLogTypeEnum.UPDATE)
    @Operation(summary = "修改")
    @SaCheckPermission("textSms:account:template:update")
    @PutMapping
    public Result<Object> add(@RequestBody @Valid SmsRegisterCustomTemplateUpdateDTO updateDTO) {
        smsRegisterCustomTemplateService.updateSmsAccountTemplate(updateDTO);

        return ResultUtil.success("修改成功");
    }

    @OperateLog(name = "删除短信账号模板", type = OperateLogTypeEnum.DELETE)
    @Operation(summary = "删除")
    @SaCheckPermission("textSms:account:template:delete")
    @DeleteMapping("/{ids}")
    public Result<Object> delByIds(@PathVariable @NotNull Long[] ids) {
        smsRegisterCustomTemplateService.deleteSmsAccountTemplate(ids);

        return ResultUtil.success("删除成功");
    }
}
