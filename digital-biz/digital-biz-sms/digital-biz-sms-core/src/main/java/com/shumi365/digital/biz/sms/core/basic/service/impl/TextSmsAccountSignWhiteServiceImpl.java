package com.shumi365.digital.biz.sms.core.basic.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.ArrayUtil;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shumi365.digital.biz.sms.account.domain.entity.SmsAccount;
import com.shumi365.digital.biz.sms.account.service.ISmsAccountService;
import com.shumi365.digital.biz.sms.core.basic.domain.dto.TextSmsAccountSignWhiteAddDTO;
import com.shumi365.digital.biz.sms.core.basic.domain.dto.TextSmsAccountSignWhiteUpdateDTO;
import com.shumi365.digital.biz.sms.core.basic.domain.entity.TextSmsAccountSignWhite;
import com.shumi365.digital.biz.sms.core.basic.domain.query.TextSmsAccountSignWhitePageQuery;
import com.shumi365.digital.biz.sms.core.basic.mapper.TextSmsAccountSignWhiteMapper;
import com.shumi365.digital.biz.sms.core.basic.service.ITextSmsAccountSignWhiteService;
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
 * 短信账号签名白名单管理接口实现
 * @author qun
 */
@Slf4j
@Service
@Transactional
@RequiredArgsConstructor
public class TextSmsAccountSignWhiteServiceImpl extends BaseServiceImpl<TextSmsAccountSignWhiteMapper, TextSmsAccountSignWhite> implements ITextSmsAccountSignWhiteService {

    private final RedisTemplateHelper redisTemplate;

    private final ISmsAccountService smsAccountService;

    @Override
    public PageVo<TextSmsAccountSignWhite> listByPage(TextSmsAccountSignWhitePageQuery pageQuery) {
        Page<TextSmsAccountSignWhite> page = page(pageQuery.toPage(), pageQuery.toLambdaQueryWrapper());

        return PageVoUtil.create(page.getRecords(), page.getTotal());
    }

    @Override
    public TextSmsAccountSignWhite selectById(Long id) {
        return getById(id);
    }

    @Override
    public void addSmsAccountSignWhite(TextSmsAccountSignWhiteAddDTO addDTO) {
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

        TextSmsAccountSignWhite textSmsAccountSignWhite = BeanUtil.toBean(addDTO, TextSmsAccountSignWhite.class);
        textSmsAccountSignWhite.setCustomerId(smsAccount.getCustomerId());

        save(textSmsAccountSignWhite);
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void addSmsAccountSignWhiteBatch(List<TextSmsAccountSignWhiteAddDTO> addList) {
        if (null == addList || addList.isEmpty()) {
            throw new MyException("参数不能为空");
        }

        for (TextSmsAccountSignWhiteAddDTO textSmsAccountSignWhiteAddDTO : addList) {
            addSmsAccountSignWhite(textSmsAccountSignWhiteAddDTO);
        }
    }

    @Override
    public void updateSmsAccountSignWhite(TextSmsAccountSignWhiteUpdateDTO updateDTO) {
        if (null == updateDTO) {
            throw new MyException("参数不能为空");
        }
        // 校验参数
        updateDTO.validate();

        TextSmsAccountSignWhite textSmsAccountSignWhite = getById(updateDTO.getId());
        if (null == textSmsAccountSignWhite) {
            throw new MyException("签名白名单不存在");
        }

        textSmsAccountSignWhite.setSignName(updateDTO.getSignName());
        textSmsAccountSignWhite.setRemark(updateDTO.getRemark());

        updateById(textSmsAccountSignWhite);
    }

    @Override
    public void deleteSmsAccountSignWhite(Long[] ids) {
        if (ArrayUtil.isEmpty(ids)) {
            throw new MyException("id不能为空");
        }
        for (Long id : ids) {
            TextSmsAccountSignWhite textSmsAccountSignWhite = getById(id);
            if (null != textSmsAccountSignWhite) {
                removeById(id);
            }
        }
    }
}