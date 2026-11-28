package com.shumi365.digital.system.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.system.domain.dto.SysLabelAddDTO;
import com.shumi365.digital.system.domain.dto.SysLabelUpdateDTO;
import com.shumi365.digital.system.domain.entity.SysLabel;
import com.shumi365.digital.system.domain.query.SysLabelPageQuery;
import com.shumi365.digital.system.domain.vo.SysLabelVo;

import java.util.List;

/**
 * 标签接口
 * @author qun
 */
public interface ISysLabelService extends BaseService<SysLabel> {

    /**
     * 分页查询
     * @param sysLabelPageQuery
     * @return
     */
    PageVo<SysLabelVo> listByPage(SysLabelPageQuery sysLabelPageQuery);

    /**
     * 根据Id获取
     * @param labelId
     * @return
     */
    SysLabelVo selectLabelById(Long labelId);

    /**
     * 获取全部
     * @param
     * @return
     */
    List<SysLabelVo> selectList();

    /**
     * 添加
     * @param sysLabelAddDTO
     */
    void addSysLabel(SysLabelAddDTO sysLabelAddDTO);

    /**
     * 修改
     * @param sysLabelUpdateDTO
     */
    void updateSysLabel(SysLabelUpdateDTO sysLabelUpdateDTO);

    /**
     * 根据id删除
     * @param ids
     */
    void deleteSysLabelByIds(Long[] ids);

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
     * 根据标签名称判断是否唯一
     * @param id 主键
     * @param label 标签
     */
    void checkLabelUnique(Long id, String label);
}
