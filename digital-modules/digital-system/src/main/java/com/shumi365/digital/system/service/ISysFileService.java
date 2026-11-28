package com.shumi365.digital.system.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.system.domain.entity.SysFile;
import com.shumi365.digital.system.domain.query.SysFilePageQuery;
import com.shumi365.digital.system.domain.vo.SysFileVo;

/**
 * 文件管理接口
 * @author qun
 */
public interface ISysFileService extends BaseService<SysFile> {

    /**
     * 分页查询
     * @param pageQuery
     * @return
     */
    PageVo<SysFileVo> listByPage(SysFilePageQuery pageQuery);

    /**
     * 根据id删除
     * @param ids
     */
    void deleteSysFileByIds(Long[] ids);
}