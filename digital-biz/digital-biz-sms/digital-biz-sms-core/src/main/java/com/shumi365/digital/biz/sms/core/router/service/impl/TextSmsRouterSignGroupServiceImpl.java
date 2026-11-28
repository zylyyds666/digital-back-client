package com.shumi365.digital.biz.sms.core.router.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ArrayUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shumi365.digital.biz.sms.core.router.domain.dto.TextSmsRouterSignGroupAddDTO;
import com.shumi365.digital.biz.sms.core.router.domain.dto.TextSmsRouterSignGroupUpdateDTO;
import com.shumi365.digital.biz.sms.core.router.domain.entity.TextSmsRouterSignGroup;
import com.shumi365.digital.biz.sms.core.router.domain.query.TextSmsRouterSignGroupPageQuery;
import com.shumi365.digital.biz.sms.core.router.mapper.TextSmsRouterSignGroupMapper;
import com.shumi365.digital.biz.sms.core.router.service.ITextSmsRouterSignGroupService;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.redis.RedisTemplateHelper;
import com.shumi365.digital.core.common.utils.PageVoUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 文本短信路由签名分组管理接口实现
 * @author qun
 */
@Slf4j
@Service
@Transactional
@RequiredArgsConstructor
public class TextSmsRouterSignGroupServiceImpl extends BaseServiceImpl<TextSmsRouterSignGroupMapper, TextSmsRouterSignGroup> implements ITextSmsRouterSignGroupService {

    private final RedisTemplateHelper redisTemplate;

    @Override
    public PageVo<TextSmsRouterSignGroup> listByPage(TextSmsRouterSignGroupPageQuery pageQuery) {
        Page<TextSmsRouterSignGroup> page = page(pageQuery.toPage(), pageQuery.toLambdaQueryWrapper());

        return PageVoUtil.create(page.getRecords(), page.getTotal());
    }

    @Override
    public TextSmsRouterSignGroup selectById(Long id) {
        return getById(id);
    }

    @Override
    public void addRouterSignGroup(TextSmsRouterSignGroupAddDTO addDTO) {
        if (null == addDTO) {
            throw new MyException("参数不能为空");
        }
        // 校验参数
        addDTO.validate();

        TextSmsRouterSignGroup textSmsRouterSignGroup = BeanUtil.toBean(addDTO, TextSmsRouterSignGroup.class);

        save(textSmsRouterSignGroup);
    }

    @Override
    public void updateRouterSignGroup(TextSmsRouterSignGroupUpdateDTO updateDTO) {
        if (null == updateDTO) {
            throw new MyException("参数不能为空");
        }
        // 校验参数
        updateDTO.validate();

        TextSmsRouterSignGroup textSmsRouterSignGroup = getById(updateDTO.getId());
        if (null == textSmsRouterSignGroup) {
            throw new MyException("数据不存在");
        }

        BeanUtil.copyProperties(updateDTO, textSmsRouterSignGroup, "id");

        updateById(textSmsRouterSignGroup);
    }

    @Override
    public void deleteRouterSignGroup(Long[] ids) {
        if (ArrayUtil.isEmpty(ids)) {
            throw new MyException("id不能为空");
        }
        for (Long id : ids) {
            TextSmsRouterSignGroup textSmsRouterSignGroup = getById(id);
            if (null != textSmsRouterSignGroup) {
                removeById(id);
            }
        }
    }

    @Override
    public void checkRouterSignGroupNameUnique(Long id, String routerSignGroupName) {
        boolean exists = baseMapper.exists(new LambdaQueryWrapper<TextSmsRouterSignGroup>().eq(TextSmsRouterSignGroup::getRouterSignGroupName, routerSignGroupName).ne(null != id, TextSmsRouterSignGroup::getId, id));
        if (exists) {
            throw new MyException("路由签名分组名称已存在:{}", routerSignGroupName);
        }
    }

    @Override
    public void checkIdExists(Long id) {
        boolean exists = baseMapper.exists(new LambdaQueryWrapper<TextSmsRouterSignGroup>().eq(TextSmsRouterSignGroup::getId, id));
        if (!exists) {
            throw new MyException("路由签名分组Id不存在:{}", id);
        }
    }
}