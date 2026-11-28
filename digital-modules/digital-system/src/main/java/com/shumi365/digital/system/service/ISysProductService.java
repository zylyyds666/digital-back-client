package com.shumi365.digital.system.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.system.domain.dto.SysProductAddDTO;
import com.shumi365.digital.system.domain.dto.SysProductUpdateDTO;
import com.shumi365.digital.system.domain.entity.SysProduct;
import com.shumi365.digital.system.domain.query.SysProductPageQuery;

import java.util.List;

/**
 * 产品接口
 * @author qun
 */
public interface ISysProductService extends BaseService<SysProduct> {

    /**
     * 分页查询
     * @param pageQuery 分页查询参数
     * @return 分页数据
     */
    PageVo<SysProduct> listByPage(SysProductPageQuery pageQuery);

    /**
     * 根据id获取
     * @param id 主键
     * @return 产品
     */
    SysProduct selectById(String id);

    /**
     * 根据产品代码获取
     * @param productCode 产品代码
     * @return 产品
     */
    SysProduct selectByProductCode(String productCode);

    /**
     * 根据产品代码获取
     * @param productCode 产品代码
     * @return 产品名称
     */
    String selectProductNameByProductCode(String productCode);

    /**
     * 根据地域编码获取子数据
     * @param productCode 产品代码
     * @return
     */
    List<SysProduct> selectChildrenByProductCode(String productCode);

    /**
     * 添加
     * @param addDTO 新增参数
     */
    void addSysProduct(SysProductAddDTO addDTO);

    /**
     * 修改
     * @param updateDTO 修改参数
     */
    void updateSysProduct(SysProductUpdateDTO updateDTO);

    /**
     * 根据id删除
     * @param ids id
     */
    void deleteSysProductByIds(Long[] ids);

    /**
     * 检测产品代码是否唯一
     * @param id 主键
     * @param productCode 产品代码
     */
    void checkProductCodeUnique(Long id, String productCode);

    /**
     * 检测产品名称是否唯一
     * @param id 主键
     * @param productName 产品名称
     * @return
     */
    void checkProductNameUnique(Long id, String productName);

    /**
     * 检测产品编码是否存在
     * @param productCode 产品代码
     */
    void checkProductCodeExists(String productCode);
}