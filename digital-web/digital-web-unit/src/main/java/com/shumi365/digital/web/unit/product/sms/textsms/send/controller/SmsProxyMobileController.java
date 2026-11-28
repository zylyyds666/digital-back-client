package com.shumi365.digital.web.unit.product.sms.textsms.send.controller;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.auth.utils.LoginUtil;
import com.shumi365.digital.biz.sms.register.domain.entity.SmsRegisterCustomContact;
import com.shumi365.digital.biz.sms.register.service.ISmsRegisterCustomContactService;
import com.shumi365.digital.biz.sms.send.domain.entity.SmsProxyMobile;
import com.shumi365.digital.biz.sms.send.domain.query.SmsProxyMobilePageQuery;
import com.shumi365.digital.biz.sms.send.domain.vo.SmsProxyMobileCountVO;
import com.shumi365.digital.biz.sms.send.enums.SmsProxyMobileStatusEnum;
import com.shumi365.digital.biz.sms.send.enums.SmsProxySourceEnum;
import com.shumi365.digital.biz.sms.send.service.ISmsProxyMobileService;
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
import org.springframework.web.multipart.MultipartFile;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import java.util.Arrays;
import java.util.List;

/**
 * 代发手机号管理接口
 */
@Slf4j
@RestController
@Tag(name = "代发手机号管理接口")
@RequestMapping("/smsSend/proxyMobile")
public class SmsProxyMobileController {

    @Autowired
    private ISmsProxyMobileService smsProxyMobileService;

    @Autowired
    private ISmsRegisterCustomContactService contactService;

    @Autowired
    private ISysUserPartnerService sysUserPartnerService;

    private Long getCustomerId() {
        SysUserPartner sysUserPartner = sysUserPartnerService.selectByUserId(LoginUtil.getLoginUserId());
        if (null == sysUserPartner) {
            throw new MyException("客户信息不存在");
        }
        return sysUserPartner.getPartnerId();
    }

    @Operation(summary = "分页查询")
    @GetMapping("/page")
    public Result<PageVo<SmsProxyMobile>> page(SmsProxyMobilePageQuery pageQuery) {
        PageVo<SmsProxyMobile> pageVo = smsProxyMobileService.listByPage(pageQuery);
        convertToChinese(pageVo.getRows());
        return ResultUtil.data(pageVo);
    }

    /**
     * 手动添加（手机号用英文逗号拼接）
     */

    @Operation(summary = "手动添加")
    @PostMapping("/manual")
    public Result<Long> addManual(@RequestBody SmsProxyManualAddDTO dto) {
        if (StrUtil.isBlank(dto.getMobiles())) {
            throw new MyException("手机号不能为空");
        }
        String[] mobileArr = dto.getMobiles().split(",");
        Long resultKey = smsProxyMobileService.addManual(Arrays.asList(mobileArr), SmsProxySourceEnum.MANUAL.getValue());
        return ResultUtil.data(resultKey);
    }

    /**
     * 通讯录添加（根据分组ID查询手机号）
     */

    @Operation(summary = "通讯录添加")
    @PostMapping("/contactBook")
    public Result<Long> addFromContactBook(
                                           @RequestParam @NotEmpty(message = "分组ID列表不能为空") List<Long> groupIds
                                          ) {
        LambdaQueryWrapper<SmsRegisterCustomContact> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SmsRegisterCustomContact::getCustomerId, getCustomerId())
               .in(SmsRegisterCustomContact::getGroupId, groupIds)
               .isNotNull(SmsRegisterCustomContact::getPhone)
               .select(SmsRegisterCustomContact::getPhone);
        List<String> mobileList = contactService.list(wrapper).stream()
                .map(SmsRegisterCustomContact::getPhone)
                .filter(phone -> phone != null && !phone.isEmpty())
                .distinct()
                .collect(java.util.stream.Collectors.toList());
        if (mobileList.isEmpty()) {
            throw new MyException("所选分组下没有有效的手机号");
        }
        Long resultKey = smsProxyMobileService.addManual(mobileList, SmsProxySourceEnum.CONTACT_BOOK.getValue());
        return ResultUtil.data(resultKey);
    }

    /**
     * Excel导入
     */
    @Operation(summary = "Excel导入")
    @PostMapping("/import")
    public Result<Long> importExcel(@RequestParam("file") MultipartFile file
                                    ) {
        Long resultKey = smsProxyMobileService.importExcel(file);
        return ResultUtil.data(resultKey);
    }

    /**
     * 模板变量导入(手机号+变量列)
     * Excel格式：手机号 | 变量1 | 变量2 | ...
     */
    @Operation(summary = "模板变量导入")
    @PostMapping("/importVariableTemplate")
    public Result<SmsProxyMobileCountVO> importVariableTemplate(@RequestParam("file") MultipartFile file) {
        SmsProxyMobileCountVO vo = smsProxyMobileService.importVariableTemplate(file);
        return ResultUtil.data(vo);
    }

    @Operation(summary = "根据uniqueKey统计各状态数量")
    @GetMapping("/count/{uniqueKey}")
    public Result<SmsProxyMobileCountVO> countByUniqueKey(@PathVariable Long uniqueKey) {
        return ResultUtil.data(smsProxyMobileService.countByUniqueKey(uniqueKey));
    }

    @Operation(summary = "删除")
    @DeleteMapping("/{ids}")
    public Result<Object> delByIds(@PathVariable String ids) {
        String[] idArray = ids.split(",");
        Long[] longIds = new Long[idArray.length];
        for (int i = 0; i < idArray.length; i++) {
            longIds[i] = Long.parseLong(idArray[i]);
        }
        smsProxyMobileService.removeByIds(java.util.Arrays.asList(longIds));
        return ResultUtil.success("删除成功");
    }



    private void convertToChinese(List<SmsProxyMobile> list) {
        list.forEach(item -> {
            item.setSourceName(SmsProxySourceEnum.getDescriptionByValue(item.getSource()));
            item.setStatusName(SmsProxyMobileStatusEnum.getDescriptionByValue(item.getStatus()));
        });
    }
}
