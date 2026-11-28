package com.shumi365.digital.partner.service;

import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.partner.domain.dto.CompanyAddDTO;
import com.shumi365.digital.partner.domain.dto.CompanyUpdateDTO;
import com.shumi365.digital.partner.domain.entity.Company;
import com.shumi365.digital.partner.domain.query.CompanyPageQuery;

/**
 * 公司接口
 * @author qun
 */
public interface ICompanyService extends BaseService<Company> {

    /**
     * 分页查询
     * @param pageQuery 查询参数
     * @return 分页数据
     */
    PageVo<Company> listByPage(CompanyPageQuery pageQuery);

    /**
     * 根据主键获取
     * @param id 主键
     * @return Company
     */
    Company selectById(Long id);

    /**
     * 添加
     * @param addDTO 添加参数
     */
    void addCompany(CompanyAddDTO addDTO);

    /**
     * 添加
     * @param updateDTO 修改参数
     */
    void updateCompany(CompanyUpdateDTO updateDTO);

    /**
     * 根据id删除
     * @param ids 主键
     */
    void deleteCompanyByIds(Long[] ids);

    /**
     * 检测公司是否存在
     * @param companyId 公司Id
     */
    void checkCompanyExists(Long companyId);
}