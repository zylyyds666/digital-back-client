package com.shumi365.digital.common.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import com.shumi365.digital.core.common.domain.vo.Result;
import com.shumi365.digital.core.common.utils.ResultUtil;
import com.shumi365.digital.system.service.ISysDictDataService;
import com.shumi365.digital.system.vo.DictDataVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.constraints.NotBlank;
import java.util.List;

@Slf4j
@RestController
@Tag(name = "通用接口")
@RequestMapping("/common/dictType")
public class CommonDictController {

    @Autowired
    private ISysDictDataService sysDictDataService;

    @Operation(summary = "获取字典数据列表")
    @GetMapping("/{dictType}")
    public Result<List<DictDataVo>> getDictTypeDataList(@PathVariable @NotBlank String dictType) {
        return ResultUtil.data(sysDictDataService.selectListVoByDictType(dictType));
    }
}
