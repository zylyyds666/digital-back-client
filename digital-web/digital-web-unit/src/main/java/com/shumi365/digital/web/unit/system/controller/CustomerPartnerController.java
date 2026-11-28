package com.shumi365.digital.web.unit.system.controller;

import com.shumi365.digital.auth.utils.LoginUtil;
import com.shumi365.digital.core.common.annotation.OperateLog;
import com.shumi365.digital.core.common.domain.vo.Result;
import com.shumi365.digital.core.common.enums.OperateLogTypeEnum;
import com.shumi365.digital.core.common.enums.PartnerCategoryEnum;
import com.shumi365.digital.core.common.utils.ResultUtil;
import com.shumi365.digital.partner.domain.entity.Customer;
import com.shumi365.digital.partner.service.ICustomerService;
import com.shumi365.digital.system.domain.dto.UnitPartnerAddDTO;
import com.shumi365.digital.system.domain.dto.UnitPartnerUpdateDTO;
import com.shumi365.digital.system.domain.entity.SysUserPartner;
import com.shumi365.digital.system.service.ISysUserPartnerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

/**
 * @author qun
 */
@Slf4j
@RestController
@Tag(name = "客户企业管理接口")
@RequestMapping({"/customer/partner", "/finance/partner"})
public class CustomerPartnerController {

    @Autowired
    private ISysUserPartnerService sysUserPartnerService;

    @Autowired
    private ICustomerService customerService;

    @Operation(summary = "获取合作伙伴信息")
    @GetMapping("/getInfo")
    public Result<Customer> getInfo() {
        Customer customer = null;

        SysUserPartner sysUserPartner = sysUserPartnerService.selectByUserId(LoginUtil.getLoginUserId());
        if (null != sysUserPartner) {
            customer = customerService.selectById(sysUserPartner.getPartnerId());
        }

        return ResultUtil.data(customer);
    }

    @OperateLog(name = "添加合作伙伴", type = OperateLogTypeEnum.INSERT)
    @Operation(summary = "添加合作伙伴")
    @PostMapping
    public Result<Object> add(@RequestBody @Valid UnitPartnerAddDTO addDTO) {
        addDTO.setUserId(LoginUtil.getLoginUserId());
        addDTO.setCategory(PartnerCategoryEnum.custom.getValue());
//        sysPartnerService.addUnitPartner(addDTO);

        return ResultUtil.success("添加成功");
    }

    @OperateLog(name = "修改合作伙伴", type = OperateLogTypeEnum.UPDATE)
    @Operation(summary = "修改合作伙伴")
    @PutMapping
    public Result<Object> edit(@RequestBody @Valid UnitPartnerUpdateDTO updateDTO) {
//        sysPartnerService.updateUnitPartner(updateDTO);
        return ResultUtil.success("修改成功");
    }

}
