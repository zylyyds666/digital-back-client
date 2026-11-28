package com.shumi365.digital.partner.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.ObjUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.utils.PageVoUtil;
import com.shumi365.digital.partner.domain.dto.CompanyAddDTO;
import com.shumi365.digital.partner.domain.dto.CompanyUpdateDTO;
import com.shumi365.digital.partner.domain.entity.Company;
import com.shumi365.digital.partner.domain.query.CompanyPageQuery;
import com.shumi365.digital.partner.mapper.CompanyMapper;
import com.shumi365.digital.partner.service.ICompanyService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 公司接口实现
 * @author qun
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class CompanyServiceImpl extends BaseServiceImpl<CompanyMapper, Company> implements ICompanyService {

    @Override
    public PageVo<Company> listByPage(CompanyPageQuery pageQuery) {
        Page<Company> page = this.page(pageQuery.toPage(), pageQuery.toLambdaQueryWrapper());
        return PageVoUtil.create(page.getRecords(), page.getTotal());
    }

    @Override
    public Company selectById(Long id) {
        return baseMapper.selectById(id);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void addCompany(CompanyAddDTO addDTO) {
        if (null == addDTO) {
            throw new MyException("参数不能为空");
        }
        // 检测参数
        addDTO.validate();

        Company Company = BeanUtil.toBean(addDTO, Company.class);
        save(Company);
    }

    @Override
    public void updateCompany(CompanyUpdateDTO updateDTO) {
        if (null == updateDTO) {
            throw new MyException("参数不能为空");
        }
        // 检测参数
        updateDTO.validate();

        Long id = updateDTO.getId();
        Company Company = getById(id);
        if (null == Company) {
            throw new MyException("数据不存在,id:{}", id);
        }

        BeanUtil.copyProperties(updateDTO, Company, "id");

        updateById(Company);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void deleteCompanyByIds(Long[] ids) {
        if (ArrayUtil.isEmpty(ids)) {
            throw new MyException("id不能为空");
        }
        for (Long id : ids) {
            Company Company = getById(id);
            if (null != Company) {
                removeById(id);
            }
        }
    }

    @Override
    public void checkCompanyExists(Long companyId) {
        if (ObjUtil.isNull(companyId)) {
            throw new MyException("公司不存在");
        }

        boolean exists = baseMapper.exists(new LambdaQueryWrapper<Company>().eq(Company::getId, companyId));
        if (!exists) {
            throw new MyException("公司不存在,companyId:{}", companyId);
        }
    }
}