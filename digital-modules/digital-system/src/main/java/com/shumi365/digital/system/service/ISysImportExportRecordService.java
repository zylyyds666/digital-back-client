package com.shumi365.digital.system.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.system.domain.entity.SysFile;
import com.shumi365.digital.system.domain.entity.SysImportExportRecord;
import com.shumi365.digital.system.domain.query.SysFilePageQuery;
import com.shumi365.digital.system.domain.query.SysImportExportRecordPageQuery;
import com.shumi365.digital.system.domain.vo.SysFileVo;

/**
 * 导入导出管理接口
 */
public interface ISysImportExportRecordService extends BaseService<SysImportExportRecord> {


    /**
     * 分页查询
     * @param pageQuery
     * @return
     */
    PageVo<SysImportExportRecord> listByPage(SysImportExportRecordPageQuery pageQuery);

//    /**
//     * 查询导入导出
//     * @param type
//     * @param exportType
//     * @param status
//     * @return
//     */
//    Boolean existstSysImportExportRecord(String type,String exportType,String status);
}
