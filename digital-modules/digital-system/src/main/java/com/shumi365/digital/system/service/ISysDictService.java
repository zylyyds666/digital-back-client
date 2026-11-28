package com.shumi365.digital.system.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.system.domain.dto.SysDictAddDTO;
import com.shumi365.digital.system.domain.dto.SysDictUpdateDTO;
import com.shumi365.digital.system.domain.entity.SysDict;
import com.shumi365.digital.system.domain.query.SysDictPageQuery;
import com.shumi365.digital.system.domain.vo.SysDictVo;

/**
 * 字典接口
 * @author qun
 */
public interface ISysDictService extends BaseService<SysDict> {

    /**
     * 分页查询
     * @param sysDictPageQuery
     * @return
     */
    PageVo<SysDictVo> listByPage(SysDictPageQuery sysDictPageQuery);

    /**
     * 根据字典id获取
     * @param dictId
     * @return
     */
    SysDictVo selectByDictId(Long dictId);

    /**
     * 根据dictType获取
     * @param dictType
     * @return
     */
    SysDictVo selectByDictType(String dictType);

    /**
     * 添加
     * @param sysDictAddDTO
     */
    void addSysDict(SysDictAddDTO sysDictAddDTO);

    /**
     * 修改
     * @param sysDictUpdateDTO
     */
    void updateSysDict(SysDictUpdateDTO sysDictUpdateDTO);

    /**
     * 根据id删除
     * @param ids
     */
    void deleteSysDictByIds(Long[] ids);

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
     * 根据dictType判断是否唯一
     * @param id
     * @param dictType
     * @return
     */
    void checkDictTypeUnique(Long id, String dictType);
}