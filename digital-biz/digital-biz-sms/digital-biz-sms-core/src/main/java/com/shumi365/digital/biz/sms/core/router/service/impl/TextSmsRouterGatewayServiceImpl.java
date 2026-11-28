package com.shumi365.digital.biz.sms.core.router.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ArrayUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shumi365.digital.biz.sms.core.router.domain.dto.TextSmsRouterGatewayAddDTO;
import com.shumi365.digital.biz.sms.core.router.domain.dto.TextSmsRouterGatewayUpdateDTO;
import com.shumi365.digital.biz.sms.core.router.domain.entity.TextSmsRouterGateway;
import com.shumi365.digital.biz.sms.core.router.domain.entity.TextSmsRouterStrategy;
import com.shumi365.digital.biz.sms.core.router.domain.query.TextSmsRouterGatewayPageQuery;
import com.shumi365.digital.biz.sms.core.router.mapper.TextSmsRouterGatewayMapper;
import com.shumi365.digital.biz.sms.core.router.service.ITextSmsRouterGatewayService;
import com.shumi365.digital.biz.sms.core.router.service.ITextSmsRouterService;
import com.shumi365.digital.biz.sms.core.router.service.ITextSmsRouterStrategyService;
import com.shumi365.digital.biz.sms.gateway.domain.entity.SmsGateway;
import com.shumi365.digital.biz.sms.gateway.service.ISmsGatewayService;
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
 * 文本短信路由通道管理接口实现
 * @author qun
 */
@Slf4j
@Service
@Transactional
@RequiredArgsConstructor
public class TextSmsRouterGatewayServiceImpl extends BaseServiceImpl<TextSmsRouterGatewayMapper, TextSmsRouterGateway> implements ITextSmsRouterGatewayService {

    private final RedisTemplateHelper redisTemplate;

    private final ITextSmsRouterService textSmsRouterService;

    private final ITextSmsRouterStrategyService textSmsRouterStrategyService;

    private final ISmsGatewayService smsGatewayService;

    @Override
    public PageVo<TextSmsRouterGateway> listByPage(TextSmsRouterGatewayPageQuery pageQuery) {
        Page<TextSmsRouterGateway> page = page(pageQuery.toPage(), pageQuery.toLambdaQueryWrapper());

        return PageVoUtil.create(page.getRecords(), page.getTotal());
    }

    @Override
    public TextSmsRouterGateway selectById(Long id) {
        return getById(id);
    }

    @Override
    public void addRouterGateway(TextSmsRouterGatewayAddDTO addDTO) {
        if (null == addDTO) {
            throw new MyException("参数不能为空");
        }
        // 校验参数
        addDTO.validate();
        // 检测路由策略ID是否存在
        TextSmsRouterStrategy textSmsRouterStrategy = textSmsRouterStrategyService.selectById(addDTO.getRouterStrategyId());
        if (null == textSmsRouterStrategy) {
            throw new MyException("路由策略不存在:{}", addDTO.getRouterStrategyId());
        }

        SmsGateway smsGateway = smsGatewayService.selectByGateway(addDTO.getGateway());
        if (null == smsGateway) {
            throw new MyException("通道不存在");
        }

        TextSmsRouterGateway textSmsRouterGateway = BeanUtil.toBean(addDTO, TextSmsRouterGateway.class);
        textSmsRouterGateway.setRouterId(textSmsRouterStrategy.getRouterId());
        textSmsRouterGateway.setSupplierId(smsGateway.getSupplierId());
        textSmsRouterGateway.setStatus(0);

        save(textSmsRouterGateway);
    }

    @Override
    public void updateRouterGateway(TextSmsRouterGatewayUpdateDTO updateDTO) {
        if (null == updateDTO) {
            throw new MyException("参数不能为空");
        }
        // 校验参数
        updateDTO.validate();

        TextSmsRouterGateway textSmsRouterGateway = getById(updateDTO.getId());
        if (null == textSmsRouterGateway) {
            throw new MyException("数据不存在");
        }

        BeanUtil.copyProperties(updateDTO, textSmsRouterGateway, "id");

        updateById(textSmsRouterGateway);
    }

    @Override
    public void deleteRouterGateway(Long[] ids) {
        if (ArrayUtil.isEmpty(ids)) {
            throw new MyException("id不能为空");
        }
        for (Long id : ids) {
            TextSmsRouterGateway textSmsRouterGateway = getById(id);
            if (null != textSmsRouterGateway) {
                removeById(id);
            }
        }
    }

    @Override
    public void checkRouterGatewayUnique(Long id, String routerId, String gateway) {
        boolean exists = baseMapper.exists(new LambdaQueryWrapper<TextSmsRouterGateway>().eq(TextSmsRouterGateway::getRouterId, routerId).eq(TextSmsRouterGateway::getGateway, gateway).ne(null != id, TextSmsRouterGateway::getId, id));
        if (exists) {
            throw new MyException("路由通道已存在，routerId:{},gateway:{}", routerId, gateway);
        }
    }
}