package com.shumi365.digital.system.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.system.domain.dto.SysAreaAddDTO;
import com.shumi365.digital.system.domain.dto.SysAreaUpdateDTO;
import com.shumi365.digital.system.domain.entity.SysArea;
import com.shumi365.digital.system.domain.query.SysAreaPageQuery;
import com.shumi365.digital.core.domain.vo.AreaTreeUniAppVo;
import com.shumi365.digital.core.domain.vo.AreaTreeVo;
import com.shumi365.digital.core.domain.vo.AreaVo;

import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/**
 * 地域接口
 * @author qun
 */
public interface ISysAreaService extends BaseService<SysArea> {

    /**
     * 分页查询
     * @param sysAreaPageQuery 分页查询参数
     * @return
     */
    PageVo<SysArea> listByPage(SysAreaPageQuery sysAreaPageQuery);

    /**
     * 根据id获取
     * @param id 主键
     * @return
     */
    SysArea selectById(String id);

    /**
     * 根据级别获取
     * @param areaLevel 地域级别
     * @return
     */
    List<AreaVo> selectByAreaLevel(Integer areaLevel);

    /**
     * 根据地域编码获取
     * @param areaCode 地域编码
     * @return
     */
    SysArea selectByAreaCode(String areaCode);

    /**
     * 根据地域编码获取
     * @param areaCode 地域编码
     * @return
     */
    SysArea getByAreaCode(String areaCode);

    /**
     * 根据地域编码获取
     * @param areaCode 地域编码
     * @return
     */
    String selectValueByAreaCode(String areaCode);

    /**
     * 根据地域编码获取子数据
     * @param areaCode 地域编码
     * @return
     */
    List<AreaVo> selectChildrenByAreaCode(String areaCode);

    /**
     * 获取地域树形数据
     * @return 树形列表
     */
    List<AreaTreeVo> selectTree();

    /**
     * 获取地域树形数据
     * @return 树形列表
     */
    List<AreaTreeUniAppVo> selectTreeUniApp();

    /**
     * 获取地域map数据
     * @return MAP
     */
    Map<String, TreeMap<Integer, String>> selectMap();

    /**
     * 添加
     * @param sysAreaAddDTO 新增参数
     */
    void addSysArea(SysAreaAddDTO sysAreaAddDTO);

    /**
     * 修改
     * @param sysAreaUpdateDTO 修改参数
     */
    void updateSysArea(SysAreaUpdateDTO sysAreaUpdateDTO);

    /**
     * 根据id删除
     * @param ids id
     */
    void deleteSysAreaByIds(Long[] ids);

    /**
     * 根据地域编码判断是否唯一
     * @param id 主键
     * @param areaCode 地域编码
     * @return
     */
    void checkAreaCodeUnique(Long id, String areaCode);

    /**
     * 根据地域名称判断是否唯一
     * @param id 主键
     * @param parentCode 上级编码
     * @param areaName 地域名称
     * @return
     */
    void checkAreaNameUnique(Long id, String parentCode, String areaName);

    /**
     * 根据地域编码判断是否存在
     * @param areaCode 地域编码
     * @return
     */
    void checkAreaCodeExists(String areaCode);
}
