package com.shumi365.digital.web.unit.product.sms.textsms.account.controller;

import cn.hutool.core.collection.CollUtil;
import com.shumi365.digital.auth.utils.LoginUtil;
import com.shumi365.digital.biz.sms.register.domain.dto.SmsRegisterCustomQualificationAddDTO;
import com.shumi365.digital.biz.sms.register.domain.dto.SmsRegisterCustomQualificationUpdateDTO;
import com.shumi365.digital.biz.sms.register.domain.entity.SmsRegisterCustomQualification;
import com.shumi365.digital.biz.sms.register.domain.query.SmsRegisterCustomQualificationPageQuery;
import com.shumi365.digital.biz.sms.register.domain.query.SmsRegisterCustomQualificationQuery;
import com.shumi365.digital.biz.sms.register.service.ISmsRegisterCustomQualificationService;
import com.shumi365.digital.core.common.annotation.OperateLog;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.domain.vo.Result;
import com.shumi365.digital.core.common.enums.DictEnum;
import com.shumi365.digital.core.common.enums.OperateLogTypeEnum;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.utils.ResultUtil;
import com.shumi365.digital.system.domain.entity.SysUserPartner;
import com.shumi365.digital.system.service.ISysDictDataService;
import com.shumi365.digital.system.service.ISysFileService;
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
@Tag(name = "文本短信账号资质管理接口")
@RequestMapping("/textSms/account/qualification")
public class TextSmsAccountQualificationController {

    @Autowired
    private ISmsRegisterCustomQualificationService smsRegisterCustomQualificationService;

    @Autowired
    private ISysFileService sysFileService;

    @Autowired
    private ISysDictDataService sysDictDataService;

    @Autowired
    private ISysUserPartnerService sysUserPartnerService;

    @Operation(summary = "分页查询")
    @GetMapping("/page")
    public Result<PageVo<SmsRegisterCustomQualification>> page(SmsRegisterCustomQualificationPageQuery pageQuery) {
        SysUserPartner sysUserPartner = sysUserPartnerService.selectByUserId(LoginUtil.getLoginUserId());
        if (null == sysUserPartner) {
            throw new MyException("客户信息不存在");
        }
        pageQuery.setCustomerId(sysUserPartner.getPartnerId());
        return ResultUtil.data(smsRegisterCustomQualificationService.listByPage(pageQuery));
    }

    /**
     * 获取资质列表
     *
     * @return
     */
    @GetMapping("/list")
    public Result<List<SmsRegisterCustomQualification>> selectListByCustomerId(SmsRegisterCustomQualificationQuery query) {
        SysUserPartner sysUserPartner = sysUserPartnerService.selectByUserId(LoginUtil.getLoginUserId());
        if (null == sysUserPartner) {
            throw new MyException("客户信息不存在");
        }
        query.setCustomerId(sysUserPartner.getPartnerId());
        return ResultUtil.data(smsRegisterCustomQualificationService.selectSmsRegisterCustomQualification(query));
    }


    @Operation(summary = "获取")
    @GetMapping("/{id}")
    public Result<SmsRegisterCustomQualification> info(@PathVariable @NotNull Long id) {
        SmsRegisterCustomQualification smsAccountQualification = smsRegisterCustomQualificationService.selectById(id);
        convertDict(smsAccountQualification);
        return ResultUtil.data(smsAccountQualification);
    }

    @OperateLog(name = "添加短信账号资质", type = OperateLogTypeEnum.INSERT)
    @Operation(summary = "添加")
    @PostMapping
    public Result<Object> add(@RequestBody @Valid SmsRegisterCustomQualificationAddDTO addDTO) {
        SysUserPartner sysUserPartner = sysUserPartnerService.selectByUserId(LoginUtil.getLoginUserId());
        if (null == sysUserPartner) {
            throw new MyException("客户信息不存在");
        }
        addDTO.setCustomerId(sysUserPartner.getPartnerId());
        smsRegisterCustomQualificationService.addSmsAccountQualification(addDTO);

        return ResultUtil.success("添加成功");
    }

    @OperateLog(name = "修改短信账号资质", type = OperateLogTypeEnum.UPDATE)
    @Operation(summary = "修改")
    @PutMapping
    public Result<Object> add(@RequestBody @Valid SmsRegisterCustomQualificationUpdateDTO updateDTO) {
        smsRegisterCustomQualificationService.updateSmsAccountQualification(updateDTO);

        return ResultUtil.success("修改成功");
    }

    @OperateLog(name = "删除短信账号资质", type = OperateLogTypeEnum.DELETE)
    @Operation(summary = "删除")
    @DeleteMapping("/{ids}")
    public Result<Object> delByIds(@PathVariable @NotNull Long[] ids) {
        smsRegisterCustomQualificationService.deleteSmsAccountQualification(ids);

        return ResultUtil.success("删除成功");
    }

    public void convertDict(List<SmsRegisterCustomQualification> list) {
        if (CollUtil.isNotEmpty(list)) {
            list.stream().forEach((SmsRegisterCustomQualification smsRegisterCustomQualification) -> {
                convertDict(smsRegisterCustomQualification);
            });
        }
    }

    public void convertDict(SmsRegisterCustomQualification smsRegisterCustomQualification) {
        if (null == smsRegisterCustomQualification) {
            return;
        }
        smsRegisterCustomQualification.setDocumentTypeName(sysDictDataService.selectValueByDictTypeAndDictValue(DictEnum.document_type.getValue(), smsRegisterCustomQualification.getDocumentType()));
        smsRegisterCustomQualification.setCorporateIdCardTypeName(sysDictDataService.selectValueByDictTypeAndDictValue(DictEnum.corporateId_card_type.getValue(), smsRegisterCustomQualification.getCorporateIdCardType()));
        smsRegisterCustomQualification.setAdminIdCardTypeName(sysDictDataService.selectValueByDictTypeAndDictValue(DictEnum.corporateId_card_type.getValue(), smsRegisterCustomQualification.getAdminIdCardType()));

    }

}
