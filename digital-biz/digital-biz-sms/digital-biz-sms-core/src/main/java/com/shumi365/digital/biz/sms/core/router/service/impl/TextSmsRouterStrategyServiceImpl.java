package com.shumi365.digital.biz.sms.core.router.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.ObjUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shumi365.digital.biz.sms.core.router.domain.dto.TextSmsRouterStrategyAddDTO;
import com.shumi365.digital.biz.sms.core.router.domain.dto.TextSmsRouterStrategyUpdateDTO;
import com.shumi365.digital.biz.sms.core.router.domain.entity.TextSmsRouterStrategy;
import com.shumi365.digital.biz.sms.core.router.domain.query.TextSmsRouterStrategyPageQuery;
import com.shumi365.digital.biz.sms.core.router.mapper.TextSmsRouterStrategyMapper;
import com.shumi365.digital.biz.sms.core.router.service.ITextSmsRouterService;
import com.shumi365.digital.biz.sms.core.router.service.ITextSmsRouterSignGroupService;
import com.shumi365.digital.biz.sms.core.router.service.ITextSmsRouterStrategyService;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.enums.YesOrNoStatusEnum;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.redis.RedisTemplateHelper;
import com.shumi365.digital.core.common.utils.PageVoUtil;
import com.shumi365.digital.system.service.ISysAreaService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 文本短信路由策略管理接口实现
 *
 * @author qun
 */
@Slf4j
@Service
@Transactional
@RequiredArgsConstructor
public class TextSmsRouterStrategyServiceImpl extends BaseServiceImpl<TextSmsRouterStrategyMapper, TextSmsRouterStrategy> implements ITextSmsRouterStrategyService {

    private final RedisTemplateHelper redisTemplate;

    private final ISysAreaService sysAreaService;

    private final ITextSmsRouterService textSmsRouterService;

    private final ITextSmsRouterSignGroupService textSmsRouterSignGroupService;


    @Override
    public PageVo<TextSmsRouterStrategy> listByPage(TextSmsRouterStrategyPageQuery pageQuery) {
        Page<TextSmsRouterStrategy> page = page(pageQuery.toPage(), pageQuery.toLambdaQueryWrapper());
        convertArea(page.getRecords());
        return PageVoUtil.create(page.getRecords(), page.getTotal());
    }

    @Override
    public TextSmsRouterStrategy selectById(Long id) {
        TextSmsRouterStrategy byId = getById(id);
        convertArea(byId);
        return byId;
    }

    @Override
    public void addRouterStrategy(TextSmsRouterStrategyAddDTO addDTO) {
        if (null == addDTO) {
            throw new MyException("参数不能为空");
        }
        // 校验参数
        addDTO.validate();

        // 校验路由ID
        textSmsRouterService.checkIdExists(addDTO.getRouterId());

        // 校验地域编码
        String areaCode = addDTO.getAreaCode();
        if (StrUtil.isBlank(areaCode)) {
            areaCode = "000000";
        }
        if (!"000000".equals(areaCode)) {
            String[] areaArray = areaCode.split(",");
            for (String area : areaArray) {
                sysAreaService.checkAreaCodeExists(area);
            }
        }
        // 校验路由分组签名Id
        if (ObjUtil.isNotNull(addDTO.getRouterSignGroupId())) {
            textSmsRouterSignGroupService.checkIdExists(addDTO.getRouterSignGroupId());
        }

        if (null == addDTO.getSortNum()) {
            addDTO.setSortNum(selectMaxSortNum(addDTO.getOperator()) + 1);
        } else {
            // 查看排序值是否已存在，如果存在，则大于等于该排序值得数字都加1
            boolean exists = existsSortNum(null, addDTO.getOperator(), addDTO.getSortNum());
            if (exists) {
                this.lambdaUpdate().setSql("sort_num=sort_num+1")
                        .eq(TextSmsRouterStrategy::getOperator, addDTO.getOperator())
                        .ge(TextSmsRouterStrategy::getSortNum, addDTO.getSortNum())
                        .update();
            }
        }

        TextSmsRouterStrategy textSmsRouterStrategy = BeanUtil.toBean(addDTO, TextSmsRouterStrategy.class);

        save(textSmsRouterStrategy);
    }

    @Override
    public void updateRouterStrategy(TextSmsRouterStrategyUpdateDTO updateDTO) {
        if (null == updateDTO) {
            throw new MyException("参数不能为空");
        }
        // 校验参数
        updateDTO.validate();

        // 校验地域编码
        String areaCode = updateDTO.getAreaCode();
        if (StrUtil.isBlank(areaCode)) {
            areaCode = "000000";
        }
        if (!"000000".equals(areaCode)) {
            String[] areaArray = areaCode.split(",");
            for (String area : areaArray) {
                sysAreaService.checkAreaCodeExists(area);
            }
        }
        // 校验路由分组签名Id
        if (ObjUtil.isNotNull(updateDTO.getRouterSignGroupId())) {
            textSmsRouterSignGroupService.checkIdExists(updateDTO.getRouterSignGroupId());
        }

        TextSmsRouterStrategy textSmsRouterStrategy = getById(updateDTO.getId());
        if (null == textSmsRouterStrategy) {
            throw new MyException("数据不存在");
        }

        if (null == updateDTO.getSortNum()) {
            updateDTO.setSortNum(selectMaxSortNum(updateDTO.getOperator()) + 1);
        } else {
            // 查看排序值是否已存在，如果存在，则大于等于该排序值得数字都加1
            boolean exists = existsSortNum(updateDTO.getId(), updateDTO.getOperator(), updateDTO.getSortNum());
            if (exists) {
                this.lambdaUpdate().setSql("sort_num=sort_num+1")
                        .eq(TextSmsRouterStrategy::getOperator, updateDTO.getOperator())
                        .ge(TextSmsRouterStrategy::getSortNum, updateDTO.getSortNum())
                        .update();
            }
        }

        BeanUtil.copyProperties(updateDTO, textSmsRouterStrategy, "id","defaultFlag");

        updateById(textSmsRouterStrategy);
    }

    @Override
    public void deleteRouterStrategy(Long[] ids) {
        if (ArrayUtil.isEmpty(ids)) {
            throw new MyException("id不能为空");
        }
        for (Long id : ids) {
            TextSmsRouterStrategy textSmsRouterStrategy = getById(id);
            if (null != textSmsRouterStrategy) {

                removeById(id);
            }
        }
    }

    @Override
    public void enableRouterStrategy(Long id) {
        if (ObjUtil.isNull(id)) {
            throw new MyException("id不能为空");
        }
        TextSmsRouterStrategy byId = getById(id);
        if (null == byId) {
            throw new MyException("策略不存在");
        }
        update(new LambdaUpdateWrapper<TextSmsRouterStrategy>()
                .eq(TextSmsRouterStrategy::getId, id)
                .set(TextSmsRouterStrategy::getStatus, YesOrNoStatusEnum.NO.getValue()));
    }

    @Override
    public void disableRouterStrategy(Long id) {
        if (ObjUtil.isNull(id)) {
            throw new MyException("id不能为空");
        }
        TextSmsRouterStrategy byId = getById(id);
        if (null == byId) {
            throw new MyException("策略不存在");
        }
        update(new LambdaUpdateWrapper<TextSmsRouterStrategy>()
                .eq(TextSmsRouterStrategy::getId, id)
                .set(TextSmsRouterStrategy::getStatus, YesOrNoStatusEnum.NO.getValue()));
    }

    @Override
    public void allowRouterStrategy(Long id) {
        if (ObjUtil.isNull(id)) {
            throw new MyException("id不能为空");
        }
        TextSmsRouterStrategy byId = getById(id);
        if (null == byId) {
            throw new MyException("策略不存在");
        }
        update(new LambdaUpdateWrapper<TextSmsRouterStrategy>()
                .eq(TextSmsRouterStrategy::getId, id)
                .set(TextSmsRouterStrategy::getAllowFlag, YesOrNoStatusEnum.YES.getValue()));
    }

    @Override
    public void flagRouterStrategy(Long id) {
        if (ObjUtil.isNull(id)) {
            throw new MyException("id不能为空");
        }
        TextSmsRouterStrategy byId = getById(id);
        if (null == byId) {
            throw new MyException("策略不存在");
        }
        update(new LambdaUpdateWrapper<TextSmsRouterStrategy>()
                .eq(TextSmsRouterStrategy::getId, id)
                .set(TextSmsRouterStrategy::getAllowFlag, YesOrNoStatusEnum.NO.getValue()));
    }

    @Override
    public void checkRouterStrategyNameUnique(Long id, Long routerId, String routerStrategyName) {
        boolean exists = baseMapper.exists(new LambdaQueryWrapper<TextSmsRouterStrategy>()
                .eq(TextSmsRouterStrategy::getRouterId, routerId)
                .eq(TextSmsRouterStrategy::getStrategyName, routerStrategyName)
                .ne(null != id, TextSmsRouterStrategy::getId, id));
        if (exists) {
            throw new MyException("策略名称已存在:{}", routerStrategyName);
        }
    }

    @Override
    public void checkIdExists(Long id) {
        boolean exists = baseMapper.exists(new LambdaQueryWrapper<TextSmsRouterStrategy>().eq(TextSmsRouterStrategy::getId, id));
        if (!exists) {
            throw new MyException("路由策略Id不存在:{}", id);
        }
    }

    @Override
    public int selectMaxSortNum(Integer operator) {
        return baseMapper.selectMaxSortNum(operator);
    }

    @Override
    public boolean existsSortNum(Long id, Integer operator, int sortNum) {
        return baseMapper.exists(new LambdaQueryWrapper<TextSmsRouterStrategy>()
                .eq(TextSmsRouterStrategy::getOperator, operator)
                .eq(TextSmsRouterStrategy::getSortNum, sortNum)
                .ne(null != id, TextSmsRouterStrategy::getId, id));
    }

    public void convertArea(List<TextSmsRouterStrategy> list) {
        if (CollUtil.isNotEmpty(list)) {
            list.stream().forEach((TextSmsRouterStrategy textSmsRouterStrategy) -> {
                convertArea(textSmsRouterStrategy);
            });
        }
    }

    public void convertArea(TextSmsRouterStrategy textSmsRouterStrategy) {
        if (null == textSmsRouterStrategy) {
            return;
        }
        String valueByAreaCode = "";
        String areaCode = textSmsRouterStrategy.getAreaCode();
        if (!"000000".equals(areaCode)) {
            String[] areaArray = areaCode.split(",");
            for (String area : areaArray) {
                String data = sysAreaService.selectValueByAreaCode(area);
                if (StrUtil.isNotBlank(data)) {
                    valueByAreaCode = valueByAreaCode + "," + data;
                }
            }
            if (StrUtil.isNotBlank(valueByAreaCode)) {
                valueByAreaCode = StrUtil.removePrefix(valueByAreaCode, ",");
                textSmsRouterStrategy.setAreaCodeName(valueByAreaCode);
            }
        }
    }
}
