package com.shumi365.digital.common.controller;

import cn.hutool.core.bean.BeanUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.domain.vo.Result;
import com.shumi365.digital.core.common.utils.PageVoUtil;
import com.shumi365.digital.core.common.utils.ResultUtil;
import com.shumi365.digital.system.domain.query.SysLabelPageQuery;
import com.shumi365.digital.system.domain.vo.SysLabelSelectVo;
import com.shumi365.digital.system.domain.vo.SysLabelVo;
import com.shumi365.digital.system.service.ISysLabelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RestController
@Tag(name = "通用接口")
@RequestMapping("/common/label")
public class CommonLabelController {

    @Autowired
    private ISysLabelService sysLabelService;

    @Operation(summary = "分页查询标签")
    @GetMapping("/page")
    public Result<PageVo<SysLabelSelectVo>> page(SysLabelPageQuery sysLabelPageQuery) {
        PageVo<SysLabelVo> pageVo = sysLabelService.listByPage(sysLabelPageQuery);
        List<SysLabelSelectVo> records = BeanUtil.copyToList(pageVo.getRows(), SysLabelSelectVo.class);
        return ResultUtil.data(PageVoUtil.create(records, pageVo.getTotal()));
    }

    @Operation(summary = "获取所有标签")
    @GetMapping("/list")
    public Result<List<SysLabelSelectVo>> list() {
        List<SysLabelVo> list = sysLabelService.selectList();
        return ResultUtil.data(BeanUtil.copyToList(list, SysLabelSelectVo.class));
    }
}
