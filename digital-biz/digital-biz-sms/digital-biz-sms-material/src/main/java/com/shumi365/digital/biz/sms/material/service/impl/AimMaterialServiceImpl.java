package com.shumi365.digital.biz.sms.material.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ArrayUtil;
import cn.hutool.core.util.ObjUtil;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shumi365.digital.biz.sms.account.domain.entity.SmsAccount;
import com.shumi365.digital.biz.sms.account.service.ISmsAccountService;
import com.shumi365.digital.biz.sms.material.domain.dto.AimMaterialAddDTO;
import com.shumi365.digital.biz.sms.material.domain.entity.AimMaterial;
import com.shumi365.digital.biz.sms.material.domain.query.AimMaterialPageQuery;
import com.shumi365.digital.biz.sms.material.mapper.AimMaterialMapper;
import com.shumi365.digital.biz.sms.material.service.IAimMaterialService;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.domain.dto.AuditPassDTO;
import com.shumi365.digital.core.common.domain.dto.AuditRefuseDTO;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.enums.CheckStatusEnum;
import com.shumi365.digital.core.common.enums.YesOrNoStatusEnum;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.utils.PageVoUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;


/**
 * aim短信素材管理接口实现
 */
@Slf4j
@Service
@Transactional
@RequiredArgsConstructor
public class AimMaterialServiceImpl extends BaseServiceImpl<AimMaterialMapper, AimMaterial> implements IAimMaterialService {

    private final ISmsAccountService smsAccountService;

    @Override
    public PageVo<AimMaterial> listByPage(AimMaterialPageQuery pageQuery) {
        Page<AimMaterial> page = page(pageQuery.toPage(), pageQuery.toLambdaQueryWrapper());

        return PageVoUtil.create(page.getRecords(), page.getTotal());
    }

    @Override
    public AimMaterial selectById(Long id) {
        return getById(id);
    }

    @Override
    public void addAimSmsFodder(AimMaterialAddDTO addDTO) {
        if (null == addDTO) {
            throw new MyException("参数不能为空");
        }
        // 校验参数
        addDTO.validate();

        String account = addDTO.getAccount();
        SmsAccount smsAccount = smsAccountService.selectByAccount(account);
        if (null == smsAccount) {
            throw new MyException("账号不存在");
        }
        AimMaterial aimSmsFodder = BeanUtil.toBean(addDTO, AimMaterial.class);
        save(aimSmsFodder);
    }

    @Override
    public void deleteAimSmsFodder(Long[] ids) {
        if (ArrayUtil.isEmpty(ids)) {
            throw new MyException("id不能为空");
        }
        for (Long id : ids) {
            AimMaterial byId = getById(id);
            if (null != byId) {
                removeById(id);
            }
        }
    }

    @Override
    public void enableAimSmsFodder(Long id) {
        if (ObjUtil.isNull(id)) {
            throw new MyException("id不能为空");
        }
        AimMaterial byId = getById(id);
        if (null == byId) {
            throw new MyException("aim短信素材不存在");
        }
        this.update(new LambdaUpdateWrapper<AimMaterial>()
                .set(AimMaterial::getStatus, YesOrNoStatusEnum.NO.getValue())
                .eq(AimMaterial::getId, id));
    }

    @Override
    public void disableAimSmsFodder(Long id) {
        if (ObjUtil.isNull(id)) {
            throw new MyException("id不能为空");
        }
        AimMaterial byId = getById(id);
        if (null == byId) {
            throw new MyException("aim短信素材不存在");
        }
        this.update(new LambdaUpdateWrapper<AimMaterial>()
                .set(AimMaterial::getStatus, YesOrNoStatusEnum.YES.getValue())
                .eq(AimMaterial::getId, id));
    }

    @Override
    public void checkPass(AuditPassDTO auditPassDTO) {
        if (null == auditPassDTO) {
            throw new MyException("参数不能为空");
        }
        // 检测参数
        auditPassDTO.validate();
        Long[] ids = auditPassDTO.getIds();
        if (ArrayUtil.isEmpty(ids)) {
            throw new MyException("id不能为空");
        }
        Long checkBy = auditPassDTO.getCheckBy();
        for (Long id : ids) {
            AimMaterial byId = getById(id);
            if (null == byId) {
                throw new MyException("aim短信素材不存在");
            }
            this.update(new LambdaUpdateWrapper<AimMaterial>()
                    .set(AimMaterial::getCheckStatus, CheckStatusEnum.PASS.getValue())
                    .set(AimMaterial::getCheckBy, checkBy)
                    .set(AimMaterial::getCheckTime, new Date())
                    .eq(AimMaterial::getId, id));
        }


    }

    @Override
    public void checkRefuse(AuditRefuseDTO auditRefuseDTO) {
        if (null == auditRefuseDTO) {
            throw new MyException("参数不能为空");
        }
        // 检测参数
        auditRefuseDTO.validate();
        Long[] ids = auditRefuseDTO.getIds();
        if (ArrayUtil.isEmpty(ids)) {
            throw new MyException("id不能为空");
        }
        Long checkBy = auditRefuseDTO.getCheckBy();
        String checkMessage = auditRefuseDTO.getCheckMessage();
        for (Long id : ids) {
            AimMaterial byId = getById(id);
            if (null == byId) {
                throw new MyException("aim短信素材不存在");
            }
            this.update(new LambdaUpdateWrapper<AimMaterial>()
                    .set(AimMaterial::getCheckStatus, CheckStatusEnum.REFUSE.getValue())
                    .set(AimMaterial::getCheckBy, checkBy)
                    .set(AimMaterial::getCheckMessage, checkMessage)
                    .set(AimMaterial::getCheckTime, new Date())
                    .eq(AimMaterial::getId, id));
        }
    }
}
