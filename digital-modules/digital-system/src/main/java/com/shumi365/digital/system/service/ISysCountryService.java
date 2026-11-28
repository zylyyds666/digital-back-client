package com.shumi365.digital.system.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.system.domain.dto.SysCountryAddDTO;
import com.shumi365.digital.system.domain.dto.SysCountryUpdateDTO;
import com.shumi365.digital.system.domain.entity.SysCountry;
import com.shumi365.digital.system.domain.query.SysCountryPageQuery;

/**
 * 国家（或地区）接口
 * @author qun
 */
public interface ISysCountryService extends BaseService<SysCountry> {

    /**
     * 分页查询
     * @param sysCountryPageQuery
     * @return
     */
    PageVo<SysCountry> listByPage(SysCountryPageQuery sysCountryPageQuery);

    /**
     * 根据id获取
     * @param id
     * @return
     */
    SysCountry selectById(Long id);

    /**
     * 添加
     * @param addDTO 添加参数
     */
    void addSysCountry(SysCountryAddDTO addDTO);

    /**
     * 修改
     * @param updateDTO 修改参数
     */
    void updateSysCountry(SysCountryUpdateDTO updateDTO);

    /**
     * 根据id删除
     * @param ids
     */
    void deleteSysCountryByIds(Long[] ids);
}