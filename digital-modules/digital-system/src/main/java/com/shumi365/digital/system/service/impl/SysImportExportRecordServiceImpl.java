package com.shumi365.digital.system.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.utils.PageVoUtil;
import com.shumi365.digital.system.domain.entity.SysFile;
import com.shumi365.digital.system.domain.entity.SysImportExportRecord;
import com.shumi365.digital.system.domain.query.SysImportExportRecordPageQuery;
import com.shumi365.digital.system.mapper.SysFileMapper;
import com.shumi365.digital.system.mapper.SysImportExportRecordMapper;
import com.shumi365.digital.system.service.ISysImportExportRecordService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * 导入导出管理接口实现
 */
@Slf4j
@Service
public class SysImportExportRecordServiceImpl extends BaseServiceImpl<SysImportExportRecordMapper, SysImportExportRecord> implements ISysImportExportRecordService {

    @Override
    public PageVo<SysImportExportRecord> listByPage(SysImportExportRecordPageQuery pageQuery) {
        Page<SysImportExportRecord> page = this.page(pageQuery.toPage(), pageQuery.toLambdaQueryWrapper());

        return PageVoUtil.create(page.getRecords(), page.getTotal());
    }

//    @Override
//    public Boolean existstSysImportExportRecord(String type, String exportType, String status) {
//
//        return baseMapper.exists(new LambdaQueryWrapper<SysImportExportRecord>()
//                .eq(StrUtil.isNotBlank(type), SysImportExportRecord::getType, type)
//                .eq(StrUtil.isNotBlank(exportType), SysImportExportRecord::getExportType, exportType)
//                .eq(StrUtil.isNotBlank(status), SysImportExportRecord::getStatus, status));
//    }
}
