package com.shumi365.digital.common.controller;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.core.common.domain.vo.Result;
import com.shumi365.digital.core.common.enums.AreaCodeEnum;
import com.shumi365.digital.core.common.enums.RedisCacheKeyEnum;
import com.shumi365.digital.core.common.redis.RedisTemplateHelper;
import com.shumi365.digital.core.common.utils.ResultUtil;
import com.shumi365.digital.system.service.ISysAreaService;
import com.shumi365.digital.core.domain.vo.AreaTreeUniAppVo;
import com.shumi365.digital.core.domain.vo.AreaTreeVo;
import com.shumi365.digital.core.domain.vo.AreaVo;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.TimeUnit;

@Slf4j
@RestController
@Tag(name = "通用接口")
@RequestMapping("/common/area")
public class CommonAreaController {

    @Autowired
    private RedisTemplateHelper redisTemplate;

    @Autowired
    private ISysAreaService sysAreaService;

    @Operation(summary = "获取地域省份列表")
    @GetMapping("/provinceList")
    public Result<List<AreaVo>> provinceList() {
        return ResultUtil.data(sysAreaService.selectByAreaLevel(1));
    }

    @Operation(summary = "获取地域tree列表")
    @GetMapping("/tree")
    public Result<List<AreaTreeVo>> areaTree() {
        return ResultUtil.data(sysAreaService.selectTree());
    }

    @Operation(summary = "获取地域tree列表(uniApp)")
    @GetMapping("/tree/uniApp")
    public Result<List<AreaTreeUniAppVo>> areaTreeUniApp() {
        return ResultUtil.data(sysAreaService.selectTreeUniApp());
    }

    @Operation(summary = "获取地域MAP")
    @GetMapping("/map")
    public Result<Map<String, TreeMap<Integer, String>>> selectMap() {
        return ResultUtil.data(sysAreaService.selectMap());
    }

    @Operation(summary = "获取地域选择列表")
    @GetMapping("/selectSimpleList")
    public Result<List<AreaVo>> selectSelectSimpleList() {
        List<AreaVo> list = new ArrayList<>();

        list.add(new AreaVo().setAreaCode(AreaCodeEnum.SHANGHAI.getValue()).setAreaName(AreaCodeEnum.SHANGHAI.getDescription()));
        List<AreaVo> childrenList = sysAreaService.selectChildrenByAreaCode(AreaCodeEnum.SHANGHAI_CITY.getValue());
        if (CollUtil.isNotEmpty(childrenList)) {
            list.addAll(childrenList);
        }
        list.add(new AreaVo().setAreaCode(AreaCodeEnum.OTHER_AREA.getValue()).setAreaName(AreaCodeEnum.OTHER_AREA.getDescription()));

        return ResultUtil.data(list);
    }

    @Operation(summary = "添加访问人数")
    @GetMapping("/visitNum")
    public Result<Object> visitNum() {
        String todayStr = DateUtil.today();
        String cacheKey = RedisCacheKeyEnum.cookie_visit_name.getValue() + ":" + todayStr;
        try {
            String visitNumStr = redisTemplate.get(cacheKey);
            if (StrUtil.isNotBlank(visitNumStr)) {
                redisTemplate.incrByFloat(cacheKey, 1.0);
            } else {
                redisTemplate.setObject(cacheKey, 1, 1, TimeUnit.DAYS);
            }
        } catch (Exception e) {
            log.error("今日访问量，today：" + todayStr, e);
        }


        return ResultUtil.success("添加成功");
    }
}
