package com.shumi365.digital.biz.sms.core.router.service.impl;

import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shumi365.digital.biz.sms.core.router.domain.dto.TextSmsRouterSignGroupSignAddDTO;
import com.shumi365.digital.biz.sms.core.router.domain.entity.TextSmsRouterSignGroupSign;
import com.shumi365.digital.biz.sms.core.router.domain.query.TextSmsRouterSignGroupSignPageQuery;
import com.shumi365.digital.biz.sms.core.router.mapper.TextSmsRouterSignGroupSignMapper;
import com.shumi365.digital.biz.sms.core.router.service.ITextSmsRouterSignGroupService;
import com.shumi365.digital.biz.sms.core.router.service.ITextSmsRouterSignGroupSignService;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.redis.RedisTemplateHelper;
import com.shumi365.digital.core.common.utils.PageVoUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * 文本短信路由签名分组签名管理接口实现
 * @author qun
 */
@Slf4j
@Service
@Transactional
@RequiredArgsConstructor
public class TextSmsRouterSignGroupSignServiceImpl extends BaseServiceImpl<TextSmsRouterSignGroupSignMapper, TextSmsRouterSignGroupSign> implements ITextSmsRouterSignGroupSignService {

    private final RedisTemplateHelper redisTemplate;

    private final ITextSmsRouterSignGroupService textSmsRouterSignGroupService;

    @Override
    public PageVo<TextSmsRouterSignGroupSign> listByPage(TextSmsRouterSignGroupSignPageQuery pageQuery) {
        Page<TextSmsRouterSignGroupSign> page = page(pageQuery.toPage(), pageQuery.toLambdaQueryWrapper());

        return PageVoUtil.create(page.getRecords(), page.getTotal());
    }

    @Override
    public TextSmsRouterSignGroupSign selectById(Long id) {
        return getById(id);
    }

    @Override
    public void addRouterSignGroupSign(TextSmsRouterSignGroupSignAddDTO addDTO) {
        if (null == addDTO) {
            throw new MyException("参数不能为空");
        }
        // 校验参数
        addDTO.validate();

        // 检测路由签名分组ID是否存在
        Long routerSignGroupId = addDTO.getRouterSignGroupId();
        textSmsRouterSignGroupService.checkIdExists(routerSignGroupId);

        List<TextSmsRouterSignGroupSign> list = new ArrayList<>();
        String[] signs = addDTO.getSigns();
        Arrays.stream(signs).distinct().forEach(signName ->{
            if (StrUtil.isNotBlank(signName)) {
                signName = signName.trim();
                boolean exists = baseMapper.exists(new LambdaQueryWrapper<TextSmsRouterSignGroupSign>()
                        .eq(TextSmsRouterSignGroupSign::getSignName, signName)
                        .eq(TextSmsRouterSignGroupSign::getRouterSignGroupId, routerSignGroupId));
                if (!exists) {
                    list.add(new TextSmsRouterSignGroupSign().setRouterSignGroupId(routerSignGroupId).setSignName(signName));
                }
            }
        });

        if (!list.isEmpty()) {
            saveBatch(list);
        }
    }

    @Override
    public void deleteRouterSignGroupSign(Long[] ids) {
        if (ArrayUtil.isEmpty(ids)) {
            throw new MyException("id不能为空");
        }
        for (Long id : ids) {
            TextSmsRouterSignGroupSign textSmsRouterSignGroupSign = getById(id);
            if (null != textSmsRouterSignGroupSign) {
                removeById(id);
            }
        }
    }
}