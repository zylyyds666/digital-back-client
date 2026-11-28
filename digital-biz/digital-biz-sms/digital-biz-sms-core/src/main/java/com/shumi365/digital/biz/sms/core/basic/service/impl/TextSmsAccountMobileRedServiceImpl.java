package com.shumi365.digital.biz.sms.core.basic.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ArrayUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shumi365.digital.biz.sms.account.domain.entity.SmsAccount;
import com.shumi365.digital.biz.sms.account.service.ISmsAccountService;
import com.shumi365.digital.biz.sms.core.basic.domain.dto.TextSmsAccountMobileRedAddDTO;
import com.shumi365.digital.biz.sms.core.basic.domain.dto.TextSmsAccountMobileRedUpdateDTO;
import com.shumi365.digital.biz.sms.core.basic.domain.entity.TextSmsAccountMobileRed;
import com.shumi365.digital.biz.sms.core.basic.domain.query.TextSmsAccountMobileRedPageQuery;
import com.shumi365.digital.biz.sms.core.basic.mapper.TextSmsAccountMobileRedMapper;
import com.shumi365.digital.biz.sms.core.basic.service.ITextSmsAccountMobileRedService;
import com.shumi365.digital.biz.sms.gateway.domain.entity.SmsGateway;
import com.shumi365.digital.biz.sms.gateway.service.ISmsGatewayService;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.redis.RedisTemplateHelper;
import com.shumi365.digital.core.common.utils.PageVoUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 短信账号号码红名单管理接口实现
 * @author qun
 */
@Slf4j
@Service
@Transactional
@RequiredArgsConstructor
public class TextSmsAccountMobileRedServiceImpl extends BaseServiceImpl<TextSmsAccountMobileRedMapper, TextSmsAccountMobileRed> implements ITextSmsAccountMobileRedService {

    private final RedisTemplateHelper redisTemplate;

    private final ISmsAccountService smsAccountService;

    private final ISmsGatewayService smsGatewayService;

    @Override
    public PageVo<TextSmsAccountMobileRed> listByPage(TextSmsAccountMobileRedPageQuery pageQuery) {
        Page<TextSmsAccountMobileRed> page = page(pageQuery.toPage(), pageQuery.toLambdaQueryWrapper());

        return PageVoUtil.create(page.getRecords(), page.getTotal());
    }

    @Override
    public TextSmsAccountMobileRed selectById(Long id) {
        return getById(id);
    }

    @Override
    public void addSmsAccountMobileRed(TextSmsAccountMobileRedAddDTO addDTO) {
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

        String gateway = addDTO.getGateway();
        SmsGateway smsGateway = smsGatewayService.selectByGateway(gateway);
        if (null == smsGateway) {
            throw new MyException("通道不存在");
        }

        TextSmsAccountMobileRed textSmsAccountMobileRed = BeanUtil.toBean(addDTO, TextSmsAccountMobileRed.class);
        textSmsAccountMobileRed.setCustomerId(smsAccount.getCustomerId());
        textSmsAccountMobileRed.setSupplierId(smsGateway.getSupplierId());

        save(textSmsAccountMobileRed);
    }

    @Override
    public void updateSmsAccountMobileRed(TextSmsAccountMobileRedUpdateDTO updateDTO) {
        if (null == updateDTO) {
            throw new MyException("参数不能为空");
        }
        // 校验参数
        updateDTO.validate();

        TextSmsAccountMobileRed textSmsAccountMobileRed = getById(updateDTO.getId());
        if (null == textSmsAccountMobileRed) {
            throw new MyException("号码红名单不存在");
        }

        String gateway = updateDTO.getGateway();
        SmsGateway smsGateway = smsGatewayService.selectByGateway(gateway);
        if (null == smsGateway) {
            throw new MyException("通道不存在");
        }

        textSmsAccountMobileRed.setSupplierId(smsGateway.getSupplierId());
        textSmsAccountMobileRed.setGateway(gateway);
        textSmsAccountMobileRed.setRemark(updateDTO.getRemark());

        updateById(textSmsAccountMobileRed);
    }

    @Override
    public void deleteSmsAccountMobileRed(Long[] ids) {
        if (ArrayUtil.isEmpty(ids)) {
            throw new MyException("id不能为空");
        }
        for (Long id : ids) {
            TextSmsAccountMobileRed textSmsAccountMobileRed = getById(id);
            if (null != textSmsAccountMobileRed) {
                removeById(id);
            }
        }
    }
}