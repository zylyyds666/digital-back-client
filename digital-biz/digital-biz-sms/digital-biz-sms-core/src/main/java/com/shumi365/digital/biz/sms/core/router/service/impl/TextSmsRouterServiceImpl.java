package com.shumi365.digital.biz.sms.core.router.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shumi365.digital.biz.sms.account.domain.entity.SmsAccount;
import com.shumi365.digital.biz.sms.account.service.ISmsAccountService;
import com.shumi365.digital.biz.sms.core.router.domain.dto.TextSmsRouterAddDTO;
import com.shumi365.digital.biz.sms.core.router.domain.dto.TextSmsRouterUpdateDTO;
import com.shumi365.digital.biz.sms.core.router.domain.entity.TextSmsRouter;
import com.shumi365.digital.biz.sms.core.router.domain.entity.TextSmsRouterGateway;
import com.shumi365.digital.biz.sms.core.router.domain.entity.TextSmsRouterStrategy;
import com.shumi365.digital.biz.sms.core.router.domain.query.TextSmsRouterPageQuery;
import com.shumi365.digital.biz.sms.core.router.mapper.TextSmsRouterGatewayMapper;
import com.shumi365.digital.biz.sms.core.router.mapper.TextSmsRouterMapper;
import com.shumi365.digital.biz.sms.core.router.mapper.TextSmsRouterStrategyMapper;
import com.shumi365.digital.biz.sms.core.router.service.ITextSmsRouterService;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.enums.YesOrNoStatusEnum;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.redis.RedisTemplateHelper;
import com.shumi365.digital.core.common.utils.PageVoUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 文本短信路由管理接口实现
 *
 * @author qun
 */
@Slf4j
@Service
@Transactional
@RequiredArgsConstructor
public class TextSmsRouterServiceImpl extends BaseServiceImpl<TextSmsRouterMapper, TextSmsRouter> implements ITextSmsRouterService {

    private final RedisTemplateHelper redisTemplate;

    private final TextSmsRouterStrategyMapper textSmsRouterStrategyMapper;

    private final TextSmsRouterGatewayMapper textSmsRouterGatewayMapper;

    private final ISmsAccountService smsAccountService;

    @Override
    public PageVo<TextSmsRouter> listByPage(TextSmsRouterPageQuery pageQuery) {
        Page<TextSmsRouter> page = page(pageQuery.toPage(), pageQuery.toLambdaQueryWrapper());
        System.out.println("qqqqqqqq");
        return PageVoUtil.create(page.getRecords(), page.getTotal());
    }

    @Override
    public TextSmsRouter selectById(Long id) {
        return getById(id);
    }



    @Transactional(rollbackFor = Exception.class)
    @Override
    public void addRouter(TextSmsRouterAddDTO addDTO) {
        if (null == addDTO) {
            throw new MyException("参数不能为空");
        }
        // 校验参数
        addDTO.validate();
        // 校验路由名称
        checkRouterNameUnique(null, addDTO.getRouterName());

        TextSmsRouter textSmsRouter = BeanUtil.toBean(addDTO, TextSmsRouter.class);



        save(textSmsRouter);
    }

    @Override
    public void updateRouter(TextSmsRouterUpdateDTO updateDTO) {
        if (null == updateDTO) {
            throw new MyException("参数不能为空");
        }
        // 校验参数
        updateDTO.validate();

        // 校验路由名称
        checkRouterNameUnique(updateDTO.getId(), updateDTO.getRouterName());

        TextSmsRouter textSmsRouter = getById(updateDTO.getId());
        if (null == textSmsRouter) {
            throw new MyException("数据不存在");
        }

        BeanUtil.copyProperties(updateDTO, textSmsRouter, "id");
        Integer defaultFlag = textSmsRouter.getDefaultFlag();
        if (ObjUtil.isNotNull(defaultFlag) && defaultFlag == YesOrNoStatusEnum.YES.getValue()) {
            if (!StrUtil.equals(textSmsRouter.getBusinessType(),updateDTO.getBusinessType())){
                throw new MyException("默认路由无法修改业务类型");
            }

        }
        updateById(textSmsRouter);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteRouter(Long[] ids) {
        if (ArrayUtil.isEmpty(ids)) {
            throw new MyException("id不能为空");
        }
        for (Long id : ids) {
            TextSmsRouter textSmsRouter = getById(id);
            if (null != textSmsRouter) {
                /*List<TextSmsRouterStrategy> strategyList = textSmsRouterStrategyMapper.selectList(new LambdaQueryWrapper<TextSmsRouterStrategy>().eq(TextSmsRouterStrategy::getRouterId, id));
                if (null != strategyList && !strategyList.isEmpty()) {
                    strategyList.forEach(strategy -> {
                        textSmsRouterGatewayMapper.delete(new LambdaQueryWrapper<TextSmsRouterGateway>().eq(TextSmsRouterGateway::getRouterStrategyId, strategy.getId()));
                        textSmsRouterStrategyMapper.deleteById(strategy.getId());
                    });
                }*/
                boolean exists = smsAccountService.exists(new LambdaQueryWrapper<SmsAccount>().eq(SmsAccount::getRouterId, id));
                if (exists){
                    throw new MyException("当前路由已经绑定客户账号，无法删除");
                }
                Integer defaultFlag = textSmsRouter.getDefaultFlag();
                if (ObjUtil.isNotNull(defaultFlag) && defaultFlag == YesOrNoStatusEnum.YES.getValue()) {
                    throw new MyException("默认路由无法修改");
                }
                textSmsRouterGatewayMapper.delete(new LambdaQueryWrapper<TextSmsRouterGateway>().eq(TextSmsRouterGateway::getRouterId, id));
                textSmsRouterStrategyMapper.delete(new LambdaQueryWrapper<TextSmsRouterStrategy>().eq(TextSmsRouterStrategy::getRouterId, id));

                removeById(id);
            }
        }
    }

    @Override
    public void checkRouterNameUnique(Long id, String routerName) {
        boolean exists = baseMapper.exists(new LambdaQueryWrapper<TextSmsRouter>().eq(TextSmsRouter::getRouterName, routerName).ne(null != id, TextSmsRouter::getId, id));
        if (exists) {
            throw new MyException("路由名称已存在:{}", routerName);
        }
    }

    @Override
    public void checkIdExists(Long id) {
        boolean exists = baseMapper.exists(new LambdaQueryWrapper<TextSmsRouter>().eq(TextSmsRouter::getId, id));
        if (!exists) {
            throw new MyException("路由Id不存在:{}", id);
        }
    }

    @Override
    public TextSmsRouter selectDefaultFlagRouterByBusinessType(String businessType) {
        return baseMapper.selectOne(new LambdaQueryWrapper<TextSmsRouter>()
                .eq(TextSmsRouter::getBusinessType,businessType)
                .eq(TextSmsRouter::getDefaultFlag,"1"));
    }
}
