package com.shumi365.digital.system.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.enums.RedisCacheKeyEnum;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.redis.RedisTemplateHelper;
import com.shumi365.digital.core.common.utils.PageVoUtil;
import com.shumi365.digital.system.domain.dto.SysAreaAddDTO;
import com.shumi365.digital.system.domain.dto.SysAreaUpdateDTO;
import com.shumi365.digital.system.domain.entity.SysArea;
import com.shumi365.digital.system.domain.query.SysAreaPageQuery;
import com.shumi365.digital.system.mapper.SysAreaMapper;
import com.shumi365.digital.system.service.ISysAreaService;
import com.shumi365.digital.core.domain.vo.AreaTreeUniAppVo;
import com.shumi365.digital.core.domain.vo.AreaTreeVo;
import com.shumi365.digital.core.domain.vo.AreaVo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * 地域接口实现
 *
 * @author qun
 */
@Slf4j
@Service
public class SysAreaServiceImpl extends BaseServiceImpl<SysAreaMapper, SysArea> implements ISysAreaService {

    @Autowired
    private RedisTemplateHelper redisTemplate;

    @Override
    public PageVo<SysArea> listByPage(SysAreaPageQuery sysAreaPageQuery) {
        Page<SysArea> page = this.page(sysAreaPageQuery.toPage(), sysAreaPageQuery.toLambdaQueryWrapper());
        page.getRecords().forEach(sysArea -> sysArea.setParentName(selectValueByAreaCode(sysArea.getParentCode())));
        return PageVoUtil.create(page.getRecords(), page.getTotal());
    }

    @Override
    public SysArea selectById(String id) {
        SysArea sysArea = getById(id);
        if (null != sysArea) {
            sysArea.setParentName(selectValueByAreaCode(sysArea.getParentCode()));
        }

        return sysArea;
    }

    @Override
    public List<AreaVo> selectByAreaLevel(Integer areaLevel) {
        return BeanUtil.copyToList(list(new LambdaQueryWrapper<SysArea>()
                .eq(SysArea::getAreaLevel, areaLevel)
                .orderByAsc(SysArea::getAreaCode)), AreaVo.class);
    }

    @Override
    public SysArea selectByAreaCode(String areaCode) {
        SysArea sysArea = getByAreaCode(areaCode);

        if (null != sysArea) {
            SysArea sysAreaParent = getByAreaCode(areaCode);

            if (null != sysAreaParent) {
                sysArea.setParentName(sysAreaParent.getAreaName());
            }
        }

        return sysArea;
    }

    @Override
    public SysArea getByAreaCode(String areaCode) {
        String cacheKey = RedisCacheKeyEnum.getRedisCacheKey(RedisCacheKeyEnum.area.getValue(), areaCode);

        SysArea sysArea = redisTemplate.getObject(cacheKey, SysArea.class);
        if (null == sysArea) {
            sysArea = getOne(new LambdaQueryWrapper<SysArea>()
                    .eq(SysArea::getAreaCode, areaCode)
                    .orderByDesc(SysArea::getCreateTime), false);
            if (null != sysArea) {
                redisTemplate.setObject(cacheKey, sysArea, 60, TimeUnit.MINUTES);
            }
        }
        return sysArea;
    }

    @Override
    public String selectValueByAreaCode(String areaCode) {
        SysArea sysArea = getOne(new LambdaQueryWrapper<SysArea>()
                .eq(SysArea::getAreaCode, areaCode)
                .orderByDesc(SysArea::getCreateTime), false);

        return null == sysArea ? StrUtil.EMPTY : sysArea.getAreaName();
    }

    @Override
    public List<AreaVo> selectChildrenByAreaCode(String areaCode) {
        return BeanUtil.copyToList(this.list(new LambdaQueryWrapper<SysArea>()
                .eq(SysArea::getParentCode, areaCode)
                .orderByAsc(SysArea::getAreaCode)), AreaVo.class);
    }

    @Override
    public List<AreaTreeVo> selectTree() {
        List<AreaTreeVo> list = BeanUtil.copyToList(this.list(new LambdaQueryWrapper<SysArea>().orderByAsc(SysArea::getAreaCode)), AreaTreeVo.class);

        List<AreaTreeVo> collect = null;
        if (CollUtil.isNotEmpty(list)) {
            collect = list.stream()
                    .filter(item -> item.getParentCode().equals("0"))
                    .map(area -> {
                        area.setChildren(getChildren(area, list));
                        return area;
                    }).collect(Collectors.toList());
        }

        return collect;
    }

    @Override
    public List<AreaTreeUniAppVo> selectTreeUniApp() {
        List<AreaTreeVo> list = BeanUtil.copyToList(this.list(new LambdaQueryWrapper<SysArea>().orderByAsc(SysArea::getAreaCode)), AreaTreeVo.class);

        List<AreaTreeUniAppVo> collect = null;
        if (CollUtil.isNotEmpty(list)) {
            collect = list.stream()
                    .filter(item -> item.getParentCode().equals("0"))
                    .map(area -> {
                        AreaTreeUniAppVo uniAppVo = new AreaTreeUniAppVo();
                        uniAppVo.setValue(area.getAreaCode());
                        uniAppVo.setLabel(area.getAreaName());
                        uniAppVo.setChildren(getChildrenUniApp(area, list));
                        return uniAppVo;
                    }).collect(Collectors.toList());
        }

        return collect;
    }

    @Override
    public Map<String, TreeMap<Integer, String>> selectMap() {
        Map<String, TreeMap<Integer, String>> areaMap = new HashMap<>();

        TreeMap<Integer, String> provinceMap = new TreeMap<>();
        TreeMap<Integer, String> cityMap = new TreeMap<>();
        TreeMap<Integer, String> countyMap = new TreeMap<>();

        List<SysArea> provinceList = list(new LambdaQueryWrapper<SysArea>().eq(SysArea::getAreaLevel, 1).orderByAsc(SysArea::getAreaCode));
        if (CollUtil.isNotEmpty(provinceList)) {
            try {
                provinceList.forEach(sysArea -> provinceMap.put(Integer.parseInt(sysArea.getAreaCode()), sysArea.getAreaName()));
            } catch (Exception ignored) {

            }
        }

        List<SysArea> cityList = list(new LambdaQueryWrapper<SysArea>().eq(SysArea::getAreaLevel, 2).orderByAsc(SysArea::getAreaCode));
        if (CollUtil.isNotEmpty(cityList)) {
            try {
                cityList.forEach(sysArea -> cityMap.put(Integer.parseInt(sysArea.getAreaCode()), sysArea.getAreaName()));
            } catch (Exception ignored) {

            }
        }

        List<SysArea> countyList = list(new LambdaQueryWrapper<SysArea>().eq(SysArea::getAreaLevel, 3).orderByAsc(SysArea::getAreaCode));
        if (CollUtil.isNotEmpty(countyList)) {
            try {
                countyList.forEach(sysArea -> countyMap.put(Integer.parseInt(sysArea.getAreaCode()), sysArea.getAreaName()));
            } catch (Exception ignored) {

            }
        }

        areaMap.put("province_list", provinceMap);
        areaMap.put("city_list", cityMap);
        areaMap.put("county_list", countyMap);

        return areaMap;
    }

    private List<AreaTreeVo> getChildren(AreaTreeVo root, List<AreaTreeVo> list) {

        return list.stream()
                .filter(item -> item.getParentCode().equals(root.getAreaCode()))
                .map(area -> {
                    area.setChildren(getChildren(area, list));
                    return area;
                }).collect(Collectors.toList());
    }

    private List<AreaTreeUniAppVo> getChildrenUniApp(AreaTreeVo root, List<AreaTreeVo> list) {

        return list.stream()
                .filter(item -> item.getParentCode().equals(root.getAreaCode()))
                .map(area -> {
                    AreaTreeUniAppVo uniAppVo = new AreaTreeUniAppVo();
                    uniAppVo.setValue(area.getAreaCode());
                    uniAppVo.setLabel(area.getAreaName());
                    uniAppVo.setChildren(getChildrenUniApp(area, list));
                    return uniAppVo;
                }).collect(Collectors.toList());
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void addSysArea(SysAreaAddDTO sysAreaAddDTO) {
        if (null == sysAreaAddDTO) {
            throw new MyException("参数不能为空");
        }
        // 检测参数
        sysAreaAddDTO.validate();
        // 检测是否唯一
        checkAreaCodeUnique(null, sysAreaAddDTO.getAreaCode());
        checkAreaNameUnique(null, sysAreaAddDTO.getParentCode(), sysAreaAddDTO.getAreaName());

        int areaLevel = 1;
        if (!"0".equals(sysAreaAddDTO.getParentCode())) {
            // 检测上级编码是否存在
            SysArea sysAreaParent = selectByAreaCode(sysAreaAddDTO.getParentCode());
            if (null == sysAreaParent) {
                throw new MyException("上级编码不存在");
            }
            areaLevel = sysAreaParent.getAreaLevel() + 1;
        }

        SysArea sysArea = BeanUtil.toBean(sysAreaAddDTO, SysArea.class);
        sysArea.setAreaLevel(areaLevel);

        this.save(sysArea);
        redisTemplate.deleteByPattern(RedisCacheKeyEnum.area.getValue()+"*");
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void updateSysArea(SysAreaUpdateDTO updateDTO) {
        if (null == updateDTO) {
            throw new MyException("参数不能为空");
        }
        // 检测参数
        updateDTO.validate();
        // 检测是否唯一
        checkAreaCodeUnique(updateDTO.getId(), updateDTO.getAreaCode());
        checkAreaNameUnique(updateDTO.getId(), updateDTO.getParentCode(), updateDTO.getAreaName());

        SysArea sysArea = getById(updateDTO.getId());
        if (null == sysArea) {
            throw new MyException("数据不存在,id:{}", updateDTO.getId());
        }

        int areaLevel = 1;
        if (!"0".equals(updateDTO.getParentCode())) {
            // 检测上级编码是否存在
            SysArea sysAreaParent = selectByAreaCode(updateDTO.getParentCode());
            if (null == sysAreaParent) {
                throw new MyException("上级编码不存在");
            }
            areaLevel = sysAreaParent.getAreaLevel() + 1;
        }

        BeanUtil.copyProperties(updateDTO, sysArea, "id");
        sysArea.setAreaLevel(areaLevel);

        this.updateById(sysArea);
        redisTemplate.deleteByPattern(RedisCacheKeyEnum.area.getValue()+"*");
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void deleteSysAreaByIds(Long[] ids) {
        if (ArrayUtil.isEmpty(ids)) {
            throw new MyException("id不能为空");
        }
        for (Long id : ids) {
            SysArea sysArea = this.getById(id);
            if (null != sysArea) {
                baseMapper.deleteById(id);

                List<SysArea> list = list(new LambdaQueryWrapper<SysArea>()
                        .eq(SysArea::getParentCode, sysArea.getAreaCode())
                        .orderByAsc(SysArea::getAreaCode));
                if (null != list) {
                    list.forEach(sysAreaChild -> baseMapper.deleteById(sysAreaChild.getId()));
                }
            }
        }
        redisTemplate.deleteByPattern(RedisCacheKeyEnum.area.getValue()+"*");
    }

    @Override
    public void checkAreaCodeUnique(Long id, String areaCode) {
        boolean exists = baseMapper.exists(new LambdaQueryWrapper<SysArea>().eq(SysArea::getAreaCode, areaCode).ne(null != id, SysArea::getId, id));
        if (exists) {
            throw new MyException("地域编码已存在:{}", areaCode);
        }
    }

    @Override
    public void checkAreaNameUnique(Long id, String parentCode, String areaName) {
        boolean exists = baseMapper.exists(new LambdaQueryWrapper<SysArea>().eq(SysArea::getParentCode, parentCode).eq(SysArea::getAreaName, areaName).ne(null != id, SysArea::getId, id));
        if (exists) {
            throw new MyException("地域名称已存在,parentCode:{},areaName:{}", parentCode, areaName);
        }
    }

    @Override
    public void checkAreaCodeExists(String areaCode) {
        if (StrUtil.isBlank(areaCode)) {
            throw new MyException("地域编码不存在:{}", areaCode);
        }
        boolean exists = baseMapper.exists(new LambdaQueryWrapper<SysArea>().eq(SysArea::getAreaCode, areaCode));
        if (!exists) {
            throw new MyException("地域编码不存在,:{}", areaCode);
        }
    }
}
