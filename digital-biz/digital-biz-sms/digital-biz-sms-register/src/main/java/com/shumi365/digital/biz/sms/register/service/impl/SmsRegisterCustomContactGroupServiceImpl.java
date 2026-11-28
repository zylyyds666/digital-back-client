package com.shumi365.digital.biz.sms.register.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.ObjUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.shumi365.digital.biz.sms.register.domain.dto.SmsRegisterCustomContactGroupAddDTO;
import com.shumi365.digital.biz.sms.register.domain.dto.SmsRegisterCustomContactGroupUpdateDTO;
import com.shumi365.digital.biz.sms.register.domain.entity.SmsRegisterCustomContact;
import com.shumi365.digital.biz.sms.register.domain.entity.SmsRegisterCustomContactGroup;
import com.shumi365.digital.biz.sms.register.mapper.SmsRegisterCustomContactGroupMapper;
import com.shumi365.digital.biz.sms.register.mapper.SmsRegisterCustomContactMapper;
import com.shumi365.digital.biz.sms.register.service.ISmsRegisterCustomContactGroupService;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.exception.MyException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@Transactional
@RequiredArgsConstructor
public class SmsRegisterCustomContactGroupServiceImpl extends BaseServiceImpl<SmsRegisterCustomContactGroupMapper, SmsRegisterCustomContactGroup> implements ISmsRegisterCustomContactGroupService {

    private final SmsRegisterCustomContactMapper contactMapper;

    @Override
    public List<SmsRegisterCustomContactGroup> listTreeByCustomerId(Long customerId) {
        // 查询该客户下所有分组
        LambdaQueryWrapper<SmsRegisterCustomContactGroup> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SmsRegisterCustomContactGroup::getCustomerId, customerId);
        wrapper.orderByAsc(SmsRegisterCustomContactGroup::getSortOrder);
        List<SmsRegisterCustomContactGroup> allGroups = list(wrapper);
        return buildTree(allGroups, 0L);
    }

    private List<SmsRegisterCustomContactGroup> buildTree(List<SmsRegisterCustomContactGroup> allGroups, Long parentId) {
        List<SmsRegisterCustomContactGroup> result = new ArrayList<>();
        for (SmsRegisterCustomContactGroup group : allGroups) {
            if (ObjUtil.equal(group.getParentId(), parentId)) {
                group.setChildren(buildTree(allGroups, group.getId()));
                result.add(group);
            }
        }
        return result;
    }

    @Override
    public void add(SmsRegisterCustomContactGroupAddDTO addDTO, Long customerId) {
        if (null == addDTO) {
            throw new MyException("参数不能为空");
        }
        // 如果有父级，校验父级是否存在
        if (null != addDTO.getParentId() && addDTO.getParentId() > 0) {
            SmsRegisterCustomContactGroup parent = getById(addDTO.getParentId());
            if (null == parent) {
                throw new MyException("父级分组不存在");
            }
        }
        SmsRegisterCustomContactGroup entity = BeanUtil.toBean(addDTO, SmsRegisterCustomContactGroup.class);
        entity.setCustomerId(customerId);
        if (null == entity.getParentId()) {
            entity.setParentId(0L);
        }
        save(entity);
    }

    @Override
    public void update(SmsRegisterCustomContactGroupUpdateDTO updateDTO) {
        if (null == updateDTO || null == updateDTO.getId()) {
            throw new MyException("参数不能为空");
        }
        SmsRegisterCustomContactGroup entity = getById(updateDTO.getId());
        if (null == entity) {
            new MyException("分组不存在");
        }
        // 不能将分组移动到自己下面
        if (null != updateDTO.getParentId() && updateDTO.getParentId().equals(updateDTO.getId())) {
            throw new MyException("不能将分组移动到自身");
        }
        BeanUtil.copyProperties(updateDTO, entity, "id", "customerId");
        updateById(entity);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(Long[] ids, String deleteType) {
        if (ArrayUtil.isEmpty(ids)) {
            throw new MyException("请选择要删除的分组");
        }
        for (Long id : ids) {
            // 检查是否有子分组
            List<SmsRegisterCustomContactGroup> children = list(new LambdaQueryWrapper<SmsRegisterCustomContactGroup>().eq(SmsRegisterCustomContactGroup::getParentId, id));
            if (children.size() > 0) {
                // 递归收集所有子分组ID（包括嵌套）
                List<Long> allGroupIds = collectChildGroupIds(children);
                allGroupIds.add(id);
                Long[] allIds = allGroupIds.toArray(new Long[0]);
                // 删除所有子分组
                for (Long gid : allIds) {
                    removeById(gid);
                }
            } else {
                removeById(id);
            }

            if ("all".equals(deleteType)) {
                // 删除组+全部联系人
                List<Long> groupIdsToClean = collectAllDescendantIds(id, true);
                contactMapper.delete(new LambdaQueryWrapper<SmsRegisterCustomContact>().in(SmsRegisterCustomContact::getGroupId, groupIdsToClean));
            } else {
                // 仅删除组：将联系人移出该分组
                List<Long> groupIdsToClean = collectAllDescendantIds(id, true);
                List<SmsRegisterCustomContact> contacts = listContactsByGroupIds(groupIdsToClean);
                for (SmsRegisterCustomContact contact : contacts) {
                    contact.setGroupId(null);
                    contactMapper.updateById(contact);
                }
            }
        }
    }

    /**
     * 递归收集子分组ID列表
     */
    private List<Long> collectChildGroupIds(List<SmsRegisterCustomContactGroup> children) {
        List<Long> result = new ArrayList<>();
        for (SmsRegisterCustomContactGroup child : children) {
            result.add(child.getId());
            List<SmsRegisterCustomContactGroup> subChildren = list(new LambdaQueryWrapper<SmsRegisterCustomContactGroup>().eq(SmsRegisterCustomContactGroup::getParentId, child.getId()));
            if (!subChildren.isEmpty()) {
                result.addAll(collectChildGroupIds(subChildren));
            }
        }
        return result;
    }

    /**
     * 收集当前分组及所有后代分组的ID
     */
    private List<Long> collectAllDescendantIds(Long groupId, boolean includeSelf) {
        List<Long> result = new ArrayList<>();
        if (includeSelf) {
            result.add(groupId);
        }
        List<SmsRegisterCustomContactGroup> children = list(new LambdaQueryWrapper<SmsRegisterCustomContactGroup>().eq(SmsRegisterCustomContactGroup::getParentId, groupId));
        for (SmsRegisterCustomContactGroup child : children) {
            result.add(child.getId());
            result.addAll(collectAllDescendantIds(child.getId(), false));
        }
        return result;
    }

    private List<SmsRegisterCustomContact> listContactsByGroupIds(List<Long> groupIds) {
        if (groupIds.isEmpty()) {
            return new ArrayList<>();
        }
        return contactMapper.selectList(new LambdaQueryWrapper<SmsRegisterCustomContact>().in(SmsRegisterCustomContact::getGroupId, groupIds));
    }
}
