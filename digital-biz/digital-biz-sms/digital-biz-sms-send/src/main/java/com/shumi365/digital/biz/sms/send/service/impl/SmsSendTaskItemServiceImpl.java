package com.shumi365.digital.biz.sms.send.service.impl;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.shumi365.digital.biz.sms.send.domain.entity.SmsSendTaskItem;
import com.shumi365.digital.biz.sms.send.domain.enums.SmsItemSendStatusEnum;
import com.shumi365.digital.biz.sms.send.domain.query.SmsSendTaskItemPageQuery;
import com.shumi365.digital.biz.sms.send.mapper.SmsSendTaskItemMapper;
import com.shumi365.digital.biz.sms.send.service.ISmsSendTaskItemService;
import com.shumi365.digital.core.base.BaseServiceImpl;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.core.common.utils.PageVoUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Slf4j
@Service
public class SmsSendTaskItemServiceImpl extends BaseServiceImpl<SmsSendTaskItemMapper, SmsSendTaskItem>
        implements ISmsSendTaskItemService {

    @Resource
    private SmsSendTaskItemMapper itemMapper;

    @Override
    public PageVo<SmsSendTaskItem> listByPage(SmsSendTaskItemPageQuery pageQuery) {
        Page<SmsSendTaskItem> page = page(pageQuery.toPage(), pageQuery.toLambdaQueryWrapper());
        // 填充枚举名称
        for (SmsSendTaskItem item : page.getRecords()) {
            if (StrUtil.isNotBlank(item.getSendStatus())) {
                item.setSendStatusName(SmsItemSendStatusEnum.getDescByCode(item.getSendStatus()));
            }
        }
        return PageVoUtil.create(page.getRecords(), page.getTotal());
    }

    @Override
    public List<SmsSendTaskItem> findPendingByTaskId(Long taskId) {
        LambdaQueryWrapper<SmsSendTaskItem> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SmsSendTaskItem::getTaskId, taskId)
               .in(SmsSendTaskItem::getSendStatus, "PENDING", "FAIL")
               .orderByAsc(SmsSendTaskItem::getId);
        return list(wrapper);
    }

    @Override
    public void batchSave(List<SmsSendTaskItem> items) {
        if (items != null && !items.isEmpty()) {
            saveBatch(items, 500);
        }
    }

    @Override
    public void batchUpdateStatus(List<Long> ids, String status, String errorMsg) {
        if (ids == null || ids.isEmpty()) return;
        itemMapper.batchUpdateStatus(ids, status, errorMsg);
    }

    @Override
    public int countByStatus(Long taskId, String status) {
        LambdaQueryWrapper<SmsSendTaskItem> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SmsSendTaskItem::getTaskId, taskId)
               .eq(StrUtil.isNotBlank(status), SmsSendTaskItem::getSendStatus, status);
        return Math.toIntExact(count(wrapper));
    }
}
