package com.shumi365.digital.system.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.ListUtil;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.ObjUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import lombok.extern.slf4j.Slf4j;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.enums.MessageRangeTypeEnum;
import com.shumi365.digital.core.common.enums.YesOrNoStatusEnum;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.utils.PageVoUtil;
import com.shumi365.digital.system.domain.dto.SysMessageAddDTO;
import com.shumi365.digital.system.domain.dto.SysMessageUpdateDTO;
import com.shumi365.digital.system.domain.entity.SysMessage;
import com.shumi365.digital.system.domain.entity.SysMessageUser;
import com.shumi365.digital.system.domain.query.SysMessagePageQuery;
import com.shumi365.digital.system.domain.query.SysMessageUserPageQuery;
import com.shumi365.digital.system.domain.vo.SysMessageUserVo;
import com.shumi365.digital.system.domain.vo.SysMessageVo;
import com.shumi365.digital.system.domain.vo.SysUserMessageVo;
import com.shumi365.digital.system.mapper.SysMessageMapper;
import com.shumi365.digital.system.service.ISysMessageService;
import com.shumi365.digital.system.service.ISysMessageUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

/**
 * 消息管理接口实现
 * @author qun
 */
@Slf4j
@Service
public class SysMessageServiceImpl extends BaseServiceImpl<SysMessageMapper, SysMessage> implements ISysMessageService {

    @Autowired
    private ISysMessageUserService sysMessageUserService;

    @Override
    public PageVo<SysMessageVo> listByPage(SysMessagePageQuery pageQuery) {
        Page<SysMessage> page = page(pageQuery.toPage(), pageQuery.toLambdaQueryWrapper());
        List<SysMessageVo> records = BeanUtil.copyToList(page.getRecords(), SysMessageVo.class);
        return PageVoUtil.create(records, page.getTotal());
    }

    @Override
    public PageVo<SysUserMessageVo> listUserMessageByPage(SysMessageUserPageQuery pageQuery) {
        Long userId = pageQuery.getUserId();
        if (ObjUtil.isNull(userId)) {
            return PageVoUtil.create(ListUtil.empty(), 0);
        }

        Page<SysMessage> page = page(pageQuery.toPage(), pageQuery.toLambdaQueryWrapper());
        List<SysUserMessageVo> list = new ArrayList<>();
        if (CollUtil.isNotEmpty(page.getRecords())) {
            page.getRecords().stream().forEach((SysMessage vo) -> {
                SysUserMessageVo userMessageVo = new SysUserMessageVo();
                userMessageVo.setMessageId(vo.getId());
                userMessageVo.setType(vo.getType());
                userMessageVo.setTitle(vo.getTitle());
                userMessageVo.setContent(vo.getContent());
                userMessageVo.setStatus(vo.getStatus());
                userMessageVo.setCreateTime(vo.getCreateTime());

                SysMessageUserVo sysMessageUserVo = sysMessageUserService.selectMessageUserByMessageIdAndUserId(vo.getId(), userId);
                if (null != sysMessageUserVo) {
                    userMessageVo.setId(sysMessageUserVo.getId());
                    userMessageVo.setUserId(sysMessageUserVo.getUserId());
                    userMessageVo.setReadFlag(sysMessageUserVo.getReadFlag());
                }

                list.add(userMessageVo);
            });
        }

        return PageVoUtil.create(list, page.getTotal());
    }

    @Override
    public SysMessageVo selectMessageById(Long id) {
        return BeanUtil.copyProperties(getById(id), SysMessageVo.class);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public SysUserMessageVo selectMessageByIdAndUserId(Long id, Long userId) {
        if (ObjUtil.isNull(id) || ObjUtil.isNull(userId)) {
            return null;
        }
        SysMessageVo vo = selectMessageById(id);
        if (null == vo) {
            return null;
        }

        SysUserMessageVo userMessageVo = new SysUserMessageVo();
        userMessageVo.setMessageId(vo.getId());
        userMessageVo.setType(vo.getType());
        userMessageVo.setTitle(vo.getTitle());
        userMessageVo.setContent(vo.getContent());
        userMessageVo.setStatus(vo.getStatus());
        userMessageVo.setCreateTime(vo.getCreateTime());

        SysMessageUserVo sysMessageUserVo = sysMessageUserService.selectMessageUserByMessageIdAndUserId(id, userId);
        if (null != sysMessageUserVo) {
            userMessageVo.setId(sysMessageUserVo.getId());
            userMessageVo.setUserId(sysMessageUserVo.getUserId());
            userMessageVo.setReadFlag(sysMessageUserVo.getReadFlag());

            if (ObjUtil.equal(YesOrNoStatusEnum.NO.getValue(), sysMessageUserVo.getReadFlag())) {
                sysMessageUserService.readMessageUserByIds(sysMessageUserVo.getUserId(), new Long[]{sysMessageUserVo.getId()});
                userMessageVo.setReadFlag(YesOrNoStatusEnum.YES.getValue());
            }
        }

        return userMessageVo;
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void addMessage(SysMessageAddDTO addDTO) {
        if (null == addDTO) {
            throw new MyException("参数不能为空");
        }
        addDTO.validate();

        SysMessage sysMessage = BeanUtil.copyProperties(addDTO, SysMessage.class);

        if (ObjUtil.equal(MessageRangeTypeEnum.APPOINT.getValue(), addDTO.getRangeType())) {
            Long[] userIds = addDTO.getUserIds();
            List<SysMessageUser> messageUserList = new ArrayList<>();
            for (Long userId : userIds) {
                messageUserList.add(new SysMessageUser().setMessageId(sysMessage.getId()).setUserId(userId));
            }
            sysMessageUserService.saveBatch(messageUserList);
        }

        save(sysMessage);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void updateMessage(SysMessageUpdateDTO updateDTO) {
        if (null == updateDTO) {
            throw new MyException("参数不能为空");
        }
        updateDTO.validate();

        SysMessage sysMessage = BeanUtil.copyProperties(updateDTO, SysMessage.class);

        updateById(sysMessage);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void deleteSysMessageByIds(Long[] ids) {
        if (ArrayUtil.isEmpty(ids)) {
            throw new MyException("id不能为空");
        }

        for (Long id : ids) {
            SysMessage sysMessage = getById(id);
            if (null != sysMessage) {
                removeById(id);
                sysMessageUserService.deleteMessageUserByMessageId(id);
            }
        }
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void deleteSysMessageByUserId(Long userId) {
        sysMessageUserService.deleteMessageUserByUserId(userId);
    }
}