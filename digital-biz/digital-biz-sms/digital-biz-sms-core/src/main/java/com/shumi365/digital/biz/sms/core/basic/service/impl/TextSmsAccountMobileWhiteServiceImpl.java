package com.shumi365.digital.biz.sms.core.basic.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ArrayUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shumi365.digital.biz.sms.account.domain.entity.SmsAccount;
import com.shumi365.digital.biz.sms.account.service.ISmsAccountService;
import com.shumi365.digital.biz.sms.core.basic.domain.dto.TextSmsAccountMobileWhiteAddDTO;
import com.shumi365.digital.biz.sms.core.basic.domain.dto.TextSmsAccountMobileWhiteUpdateDTO;
import com.shumi365.digital.biz.sms.core.basic.domain.entity.TextSmsAccountMobileWhite;
import com.shumi365.digital.biz.sms.core.basic.domain.query.TextSmsAccountMobileWhitePageQuery;
import com.shumi365.digital.biz.sms.core.basic.mapper.TextSmsAccountMobileWhiteMapper;
import com.shumi365.digital.biz.sms.core.basic.service.ITextSmsAccountMobileWhiteService;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.exception.MyException;
import com.shumi365.digital.core.common.redis.RedisTemplateHelper;
import com.shumi365.digital.core.common.utils.PageVoUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 短信账号号码白名单管理接口实现
 * @author qun
 */
@Slf4j
@Service
@Transactional
@RequiredArgsConstructor
public class TextSmsAccountMobileWhiteServiceImpl extends BaseServiceImpl<TextSmsAccountMobileWhiteMapper, TextSmsAccountMobileWhite> implements ITextSmsAccountMobileWhiteService {

    private final RedisTemplateHelper redisTemplate;

    private final ISmsAccountService smsAccountService;

    @Override
    public PageVo<TextSmsAccountMobileWhite> listByPage(TextSmsAccountMobileWhitePageQuery pageQuery) {
        Page<TextSmsAccountMobileWhite> page = page(pageQuery.toPage(), pageQuery.toLambdaQueryWrapper());

        return PageVoUtil.create(page.getRecords(), page.getTotal());
    }

    @Override
    public TextSmsAccountMobileWhite selectById(Long id) {
        return getById(id);
    }

    @Override
    public void addSmsAccountMobileWhite(TextSmsAccountMobileWhiteAddDTO addDTO) {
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

        TextSmsAccountMobileWhite textSmsAccountMobileWhite = BeanUtil.toBean(addDTO, TextSmsAccountMobileWhite.class);
        textSmsAccountMobileWhite.setCustomerId(smsAccount.getCustomerId());

        save(textSmsAccountMobileWhite);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void addSmsAccountMobileWhiteBatch(List<TextSmsAccountMobileWhiteAddDTO> addList) {
        if (null == addList || addList.isEmpty()) {
            throw new MyException("参数不能为空");
        }

        for (TextSmsAccountMobileWhiteAddDTO textSmsAccountMobileWhiteAddDTO : addList) {
            addSmsAccountMobileWhite(textSmsAccountMobileWhiteAddDTO);
        }
    }

    @Override
    public void updateSmsAccountMobileWhite(TextSmsAccountMobileWhiteUpdateDTO updateDTO) {
        if (null == updateDTO) {
            throw new MyException("参数不能为空");
        }
        // 校验参数
        updateDTO.validate();

        TextSmsAccountMobileWhite textSmsAccountMobileWhite = getById(updateDTO.getId());
        if (null == textSmsAccountMobileWhite) {
            throw new MyException("号码白名单不存在");
        }

        textSmsAccountMobileWhite.setRemark(updateDTO.getRemark());

        updateById(textSmsAccountMobileWhite);
    }

    @Override
    public void deleteSmsAccountMobileWhite(Long[] ids) {
        if (ArrayUtil.isEmpty(ids)) {
            throw new MyException("id不能为空");
        }
        for (Long id : ids) {
            TextSmsAccountMobileWhite textSmsAccountMobileWhite = getById(id);
            if (null != textSmsAccountMobileWhite) {
                removeById(id);
            }
        }
    }
}