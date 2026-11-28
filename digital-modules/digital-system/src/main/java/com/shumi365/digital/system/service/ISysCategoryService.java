package com.shumi365.digital.system.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.system.domain.dto.SysCategoryAddDTO;
import com.shumi365.digital.system.domain.dto.SysCategoryUpdateDTO;
import com.shumi365.digital.system.domain.entity.SysCategory;
import com.shumi365.digital.system.domain.query.SysCategoryPageQuery;
import com.shumi365.digital.system.domain.vo.SysCategoryVo;

import java.util.List;

/**
 * 分类接口
 * @author qun
 */
public interface ISysCategoryService extends BaseService<SysCategory> {

    /**
     * 分页查询
     * @param pageQuery
     * @return
     */
    PageVo<SysCategoryVo> listByPage(SysCategoryPageQuery pageQuery);

    /**
     * 查询列表
     * @param
     * @return
     */
    List<SysCategoryVo> listAll();

    /**
     * 根据id获取
     * @param id
     * @return
     */
    SysCategoryVo selectById(Long id);

    /**
     * 根据id获取
     * @param id
     * @return
     */
    String selectValueById(Long id);

    /**
     * 添加
     * @param addDTO
     */
    void addSysCategory(SysCategoryAddDTO addDTO);

    /**
     * 修改
     * @param updateDTO
     */
    void updateSysCategory(SysCategoryUpdateDTO updateDTO);

    /**
     * 根据id删除
     * @param ids
     */
    void deleteSysCategoryByIds(Long[] ids);

    /**
     * 排序值是否存在
     * @param id
     * @param sortNum
     * @return
     */
    boolean existsSortNum(Long id, int sortNum);

    /**
     * 查询最大排序
     * @return
     */
    int selectMaxSortNum();

    /**
     * 根据分类名称判断是否唯一
     * @param id
     * @param name
     * @return
     */
    void checkNameUnique(Long id, String name);
}