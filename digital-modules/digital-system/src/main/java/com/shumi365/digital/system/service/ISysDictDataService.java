package com.shumi365.digital.system.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.system.domain.dto.SysDictDataAddDTO;
import com.shumi365.digital.system.domain.dto.SysDictDataUpdateDTO;
import com.shumi365.digital.system.domain.entity.SysDictData;
import com.shumi365.digital.system.domain.query.SysDictDataPageQuery;
import com.shumi365.digital.system.domain.vo.SysDictDataVo;
import com.shumi365.digital.system.vo.DictDataVo;

import java.util.List;

/**
 * 字典数据接口
 * @author qun
 */
public interface ISysDictDataService extends BaseService<SysDictData> {

    /**
     * 分页查询
     * @param sysDictDataPageQuery
     * @return
     */
    PageVo<SysDictDataVo> listByPage(SysDictDataPageQuery sysDictDataPageQuery);

    /**
     * 根据字典数据id获取
     * @param dictDataId
     * @return
     */
    SysDictDataVo selectByDictDataId(Long dictDataId);

    /**
     * 根据字典类型和字典数据key获取
     * @param dictType
     * @param dictValue
     * @return
     */
    SysDictDataVo selectByDictTypeAndDictValue(String dictType, String dictValue);

    /**
     * 根据字典类型和字典数据key获取
     * @param dictType
     * @param dictValue
     * @return
     */
    String selectValueByDictTypeAndDictValue(String dictType, String dictValue);

    /**
     * 根据dictType获取
     * @param dictType
     * @return
     */
    List<SysDictDataVo> selectListByDictType(String dictType);

    /**
     * 根据dictType获取
     * @param dictType
     * @return
     */
    List<DictDataVo> selectListVoByDictType(String dictType);

    /**
     * 添加
     * @param sysDictDataAddDTO
     */
    void addSysDictData(SysDictDataAddDTO sysDictDataAddDTO);

    /**
     * 修改
     * @param sysDictDataUpdateDTO
     */
    void updateSysDictData(SysDictDataUpdateDTO sysDictDataUpdateDTO);

    /**
     * 根据dictType删除
     * @param dictType
     */
    void deleteByDictType(String dictType);

    /**
     * 根据id删除
     * @param ids
     */
    void deleteSysDictByIds(Long[] ids);

    /**
     * 排序值是否存在
     * @param id
     * @param dictType
     * @param sortNum
     * @return
     */
    boolean existsSortNum(Long id, String dictType, int sortNum);

    /**
     * 查询最大排序
     * @return
     */
    int selectMaxSortNumByDictType(String dictType);

    /**
     * 根据字典类型和字典值判断是否存在
     * @param dictType
     * @param dictValue
     */
    boolean existsDictValueByDictType(String dictType, String dictValue);

    /**
     * 判断字典标签是否唯一
     * @param id
     * @param dictType
     * @param dictLabel
     */
    void checkDictLabelUnique(Long id, String dictType, String dictLabel);

    /**
     * 判断字典键值是否唯一
     * @param id
     * @param dictType
     * @param dictValue
     */
    void checkDictValueUnique(Long id, String dictType, String dictValue);
}