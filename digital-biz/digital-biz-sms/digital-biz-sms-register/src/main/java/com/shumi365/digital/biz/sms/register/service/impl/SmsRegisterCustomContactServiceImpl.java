package com.shumi365.digital.biz.sms.register.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shumi365.digital.biz.sms.register.domain.dto.SmsRegisterCustomContactAddDTO;
import com.shumi365.digital.biz.sms.register.domain.dto.SmsRegisterCustomContactImportDTO;
import com.shumi365.digital.biz.sms.register.domain.dto.SmsRegisterCustomContactUpdateDTO;
import com.shumi365.digital.biz.sms.register.domain.entity.SmsRegisterCustomContact;
import com.shumi365.digital.biz.sms.register.domain.entity.SmsRegisterCustomContactGroup;
import com.shumi365.digital.biz.sms.register.domain.query.SmsRegisterCustomContactPageQuery;
import com.shumi365.digital.biz.sms.register.domain.vo.SmsRegisterCustomContactExportVO;
import com.shumi365.digital.biz.sms.register.mapper.SmsRegisterCustomContactGroupMapper;
import com.shumi365.digital.biz.sms.register.mapper.SmsRegisterCustomContactMapper;
import com.shumi365.digital.biz.sms.register.service.ISmsRegisterCustomContactService;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.utils.ExcelUtil;
import com.shumi365.digital.core.common.utils.PageVoUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

@Slf4j
@Service
@Transactional
@RequiredArgsConstructor
public class SmsRegisterCustomContactServiceImpl extends BaseServiceImpl<SmsRegisterCustomContactMapper, SmsRegisterCustomContact>
        implements ISmsRegisterCustomContactService {

    private final SmsRegisterCustomContactGroupMapper contactGroupMapper;

    @Override
    public PageVo<SmsRegisterCustomContact> listByPage(SmsRegisterCustomContactPageQuery pageQuery) {
        Page<SmsRegisterCustomContact> page = page(pageQuery.toPage(), pageQuery.toLambdaQueryWrapper());
        return PageVoUtil.create(page.getRecords(), page.getTotal());
    }

    @Override
    public SmsRegisterCustomContact selectById(Long id) {
        return getById(id);
    }

    @Override
    public void add(SmsRegisterCustomContactAddDTO addDTO, Long customerId) {
        if (null == addDTO) {
            throw new MyException("参数不能为空");
        }
        SmsRegisterCustomContact entity = BeanUtil.toBean(addDTO, SmsRegisterCustomContact.class);
        entity.setCustomerId(customerId);
        save(entity);
    }

    @Override
    public void addBatch(List<SmsRegisterCustomContactAddDTO> addList, Long customerId) {
        if (ArrayUtil.isEmpty(addList)) {
            throw new MyException("参数不能为空");
        }
        for (SmsRegisterCustomContactAddDTO addDTO : addList) {
            SmsRegisterCustomContact entity = BeanUtil.toBean(addDTO, SmsRegisterCustomContact.class);
            entity.setCustomerId(customerId);
            save(entity);
        }
    }

    @Override
    public int importExcel(MultipartFile file, Long groupId, Long customerId) {
        if (null == file || file.isEmpty()) {
            throw new MyException("请选择要导入的文件");
        }
        List<SmsRegisterCustomContactImportDTO> importList;
        try {
            importList = ExcelUtil.importExcel(file.getInputStream(), SmsRegisterCustomContactImportDTO.class);
        } catch (IOException e) {
            log.error("读取Excel文件失败", e);
            throw new MyException("读取Excel文件失败，请检查文件格式是否正确");
        }
        if (ArrayUtil.isEmpty(importList)) {
            throw new MyException("导入数据为空");
        }
        int count = 0;
        for (SmsRegisterCustomContactImportDTO importDTO : importList) {
            if (StrUtil.isBlank(importDTO.getPhone())) {
                continue;
            }
            SmsRegisterCustomContact entity = BeanUtil.toBean(importDTO, SmsRegisterCustomContact.class);
            entity.setCustomerId(customerId);
            entity.setGroupId(groupId);
            save(entity);
            count++;
        }
        return count;
    }

    @Override
    public void update(SmsRegisterCustomContactUpdateDTO updateDTO) {
        if (null == updateDTO || null == updateDTO.getId()) {
            throw new MyException("参数不能为空");
        }
        SmsRegisterCustomContact entity = getById(updateDTO.getId());
        if (null == entity) {
            new MyException("联系人不存在");
        }
        BeanUtil.copyProperties(updateDTO, entity, "id", "customerId");
        updateById(entity);
    }

    @Override
    public void delete(Long[] ids) {
        if (ArrayUtil.isEmpty(ids)) {
            throw new MyException("请选择要删除的联系人");
        }
        for (Long id : ids) {
            removeById(id);
        }
    }

    @Override
    public void moveToGroup(Long[] ids, Long groupId) {
        if (ArrayUtil.isEmpty(ids)) {
            throw new MyException("请选择要移动的联系人");
        }
        for (Long id : ids) {
            SmsRegisterCustomContact entity = getById(id);
            if (null != entity) {
                entity.setGroupId(groupId);
                updateById(entity);
            }
        }
    }

    @Override
    public int copyToGroup(Long[] ids, Long groupId) {
        if (ArrayUtil.isEmpty(ids)) {
            throw new MyException("请选择要复制的联系人");
        }
        int count = 0;
        for (Long id : ids) {
            SmsRegisterCustomContact source = getById(id);
            if (null == source) {
                continue;
            }
            SmsRegisterCustomContact copy = BeanUtil.toBean(source, SmsRegisterCustomContact.class);
            copy.setId(null);
            copy.setGroupId(groupId);
            save(copy);
            count++;
        }
        return count;
    }

    @Override
    public void export(SmsRegisterCustomContactPageQuery pageQuery, HttpServletResponse response) {
        List<SmsRegisterCustomContact> list = list(pageQuery.toLambdaQueryWrapper());
        List<SmsRegisterCustomContactExportVO> exportList = BeanUtil.copyToList(list, SmsRegisterCustomContactExportVO.class);
        Set<Long> groupIds = list.stream().map(SmsRegisterCustomContact::getGroupId).collect(Collectors.toSet());
        if (!groupIds.isEmpty()) {
            List<SmsRegisterCustomContactGroup> groups = contactGroupMapper.selectBatchIds(groupIds);
            Map<Long, String> groupMap = groups.stream().collect(Collectors.toMap(SmsRegisterCustomContactGroup::getId, SmsRegisterCustomContactGroup::getGroupName, (a, b) -> a));
            for (SmsRegisterCustomContactExportVO vo : exportList) {
                vo.setGroupName(groupMap.get(vo.getGroupId()));
            }
        }
        ExcelUtil.exportExcel(exportList, "联系人", SmsRegisterCustomContactExportVO.class, response);
    }

    @Override
    public Map<String, Object> countByGroup(Long customerId) {
        long totalCount = count(new LambdaQueryWrapper<SmsRegisterCustomContact>()
                .eq(SmsRegisterCustomContact::getCustomerId, customerId));
        long ungroupedCount = count(new LambdaQueryWrapper<SmsRegisterCustomContact>()
                .eq(SmsRegisterCustomContact::getCustomerId, customerId)
                .isNull(SmsRegisterCustomContact::getGroupId));

        Map<String, Object> result = new HashMap<>();
        result.put("totalCount", totalCount);
        result.put("ungroupedCount", ungroupedCount);
        return result;
    }
}
