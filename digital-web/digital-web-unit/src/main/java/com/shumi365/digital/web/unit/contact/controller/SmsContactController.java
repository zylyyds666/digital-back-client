package com.shumi365.digital.web.unit.contact.controller;

import com.shumi365.digital.auth.utils.LoginUtil;
import com.shumi365.digital.biz.sms.register.domain.dto.SmsRegisterCustomContactAddDTO;
import com.shumi365.digital.biz.sms.register.domain.dto.SmsRegisterCustomContactGroupAddDTO;
import com.shumi365.digital.biz.sms.register.domain.dto.SmsRegisterCustomContactGroupUpdateDTO;
import com.shumi365.digital.biz.sms.register.domain.dto.SmsRegisterCustomContactUpdateDTO;
import com.shumi365.digital.biz.sms.register.domain.entity.SmsRegisterCustomContact;
import com.shumi365.digital.biz.sms.register.domain.entity.SmsRegisterCustomContactGroup;
import com.shumi365.digital.biz.sms.register.domain.query.SmsRegisterCustomContactPageQuery;
import com.shumi365.digital.biz.sms.register.service.ISmsRegisterCustomContactGroupService;
import com.shumi365.digital.biz.sms.register.service.ISmsRegisterCustomContactService;
import com.shumi365.digital.core.common.annotation.OperateLog;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.domain.vo.Result;
import com.shumi365.digital.core.common.enums.OperateLogTypeEnum;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.utils.ResultUtil;
import com.shumi365.digital.system.domain.entity.SysUserPartner;
import com.shumi365.digital.system.service.ISysUserPartnerService;
import com.shumi365.digital.web.unit.contact.domain.dto.ContactMoveToGroupDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.util.List;
import java.util.Map;

/**
 * 通讯录管理接口
 */
@Slf4j
@RestController
@Tag(name = "通讯录管理接口")
@RequestMapping("/contact")
public class SmsContactController {

    @Autowired
    private ISmsRegisterCustomContactService contactService;

    @Autowired
    private ISmsRegisterCustomContactGroupService contactGroupService;

    @Autowired
    private ISysUserPartnerService sysUserPartnerService;

    /**
     * 获取当前登录用户的客户Id
     */
    private Long getCustomerId() {
        SysUserPartner sysUserPartner = sysUserPartnerService.selectByUserId(LoginUtil.getLoginUserId());
        if (null == sysUserPartner) {
            throw new MyException("客户信息不存在");
        }
        return sysUserPartner.getPartnerId();
    }

    // ==================== 联系组相关接口 ====================

    @Operation(summary = "查询联系组树")
    @GetMapping("/group/tree")
    public Result<List<SmsRegisterCustomContactGroup>> groupTree() {
        List<SmsRegisterCustomContactGroup> tree = contactGroupService.listTreeByCustomerId(getCustomerId());
        return ResultUtil.data(tree);
    }

    @Operation(summary = "查询各分组及未分组联系人数量")
    @GetMapping("/group/count")
    public Result<Map<String, Object>> groupCount() {
        return ResultUtil.data(contactService.countByGroup(getCustomerId()));
    }

    @OperateLog(name = "添加联系组", type = OperateLogTypeEnum.INSERT)
    @Operation(summary = "添加联系组")
    @PostMapping("/group")
    public Result<Object> addGroup(@RequestBody @Valid SmsRegisterCustomContactGroupAddDTO addDTO) {
        contactGroupService.add(addDTO, getCustomerId());
        return ResultUtil.success("添加成功");
    }

    @OperateLog(name = "修改联系组", type = OperateLogTypeEnum.UPDATE)
    @Operation(summary = "修改联系组")
    @PutMapping("/group")
    public Result<Object> updateGroup(@RequestBody @Valid SmsRegisterCustomContactGroupUpdateDTO updateDTO) {
        contactGroupService.update(updateDTO);
        return ResultUtil.success("修改成功");
    }

    @OperateLog(name = "删除联系组", type = OperateLogTypeEnum.DELETE)
    @Operation(summary = "删除联系组")
    @DeleteMapping("/group/{ids}")
    public Result<Object> deleteGroup(@PathVariable String ids, @RequestParam(defaultValue = "group") String deleteType) {
        String[] idArray = ids.split(",");
        Long[] longIds = new Long[idArray.length];
        for (int i = 0; i < idArray.length; i++) {
            longIds[i] = Long.parseLong(idArray[i]);
        }
        contactGroupService.delete(longIds, deleteType);
        return ResultUtil.success("删除成功");
    }

    // ==================== 联系人相关接口 ====================

    @Operation(summary = "分页查询联系人")
    @GetMapping("/page")
    public Result<PageVo<SmsRegisterCustomContact>> page(SmsRegisterCustomContactPageQuery pageQuery) {
        pageQuery.setCustomerId(getCustomerId());
        return ResultUtil.data(contactService.listByPage(pageQuery));
    }

    @Operation(summary = "获取联系人详情")
    @GetMapping("/{id}")
    public Result<SmsRegisterCustomContact> info(@PathVariable Long id) {
        return ResultUtil.data(contactService.selectById(id));
    }

    @OperateLog(name = "添加联系人", type = OperateLogTypeEnum.INSERT)
    @Operation(summary = "添加联系人")
    @PostMapping
    public Result<Object> add(@RequestBody @Valid SmsRegisterCustomContactAddDTO addDTO) {
        contactService.add(addDTO, getCustomerId());
        return ResultUtil.success("添加成功");
    }

    @OperateLog(name = "Excel导入联系人", type = OperateLogTypeEnum.INSERT)
    @Operation(summary = "Excel导入联系人")
    @PostMapping("/import")
    public Result<Object> importExcel(@RequestParam MultipartFile file, @RequestParam(required = false) Long groupId) {
        int count = contactService.importExcel(file, groupId, getCustomerId());
        return ResultUtil.success("导入成功，共" + count + "条");
    }

    @Operation(summary = "导出联系人Excel")
    @GetMapping("/export")
    public void export(SmsRegisterCustomContactPageQuery pageQuery, HttpServletResponse response) {
        pageQuery.setCustomerId(getCustomerId());
        contactService.export(pageQuery, response);
    }

    @OperateLog(name = "修改联系人", type = OperateLogTypeEnum.UPDATE)
    @Operation(summary = "修改联系人")
    @PutMapping
    public Result<Object> update(@RequestBody @Valid SmsRegisterCustomContactUpdateDTO updateDTO) {
        contactService.update(updateDTO);
        return ResultUtil.success("修改成功");
    }

    @OperateLog(name = "删除联系人", type = OperateLogTypeEnum.DELETE)
    @Operation(summary = "删除联系人")
    @DeleteMapping("/{ids}")
    public Result<Object> delete(@PathVariable String ids) {
        String[] idArray = ids.split(",");
        Long[] longIds = new Long[idArray.length];
        for (int i = 0; i < idArray.length; i++) {
            longIds[i] = Long.parseLong(idArray[i]);
        }
        contactService.delete(longIds);
        return ResultUtil.success("删除成功");
    }

    @OperateLog(name = "移动联系人到分组", type = OperateLogTypeEnum.UPDATE)
    @Operation(summary = "移动联系人到分组")
    @PutMapping("/moveToGroup")
    public Result<Object> moveToGroup(@RequestBody ContactMoveToGroupDTO moveToGroupDTO) {
        String ids = moveToGroupDTO.getIds();
        Long groupId = moveToGroupDTO.getGroupId();
        String[] idArray = ids.split(",");
        Long[] longIds = new Long[idArray.length];
        for (int i = 0; i < idArray.length; i++) {
            longIds[i] = Long.parseLong(idArray[i]);
        }
        contactService.moveToGroup(longIds, groupId);
        return ResultUtil.success("移动成功");
    }

    @OperateLog(name = "复制联系人到分组", type = OperateLogTypeEnum.INSERT)
    @Operation(summary = "复制联系人到分组")
    @PostMapping("/copyToGroup")
    public Result<Object> copyToGroup(@RequestBody ContactMoveToGroupDTO moveToGroupDTO) {
        String ids = moveToGroupDTO.getIds();
        Long groupId = moveToGroupDTO.getGroupId();
        String[] idArray = ids.split(",");
        Long[] longIds = new Long[idArray.length];
        for (int i = 0; i < idArray.length; i++) {
            longIds[i] = Long.parseLong(idArray[i]);
        }
        int count = contactService.copyToGroup(longIds, groupId);
        return ResultUtil.success("复制成功，共" + count + "条");
    }
}
