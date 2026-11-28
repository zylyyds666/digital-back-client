package com.shumi365.digital.biz.sms.send.service;


import com.shumi365.digital.biz.sms.send.domain.entity.SmsSendTaskItem;
import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;
import com.shumi365.digital.biz.sms.send.domain.query.SmsSendTaskItemPageQuery;

import java.util.List;

public interface ISmsSendTaskItemService extends BaseService<SmsSendTaskItem> {

    /**
     * 分页查询任务明细
     */
    PageVo<SmsSendTaskItem> listByPage(SmsSendTaskItemPageQuery pageQuery);

    /**
     * 根据任务ID查询待发送的明细
     */
    List<SmsSendTaskItem> findPendingByTaskId(Long taskId);

    /**
     * 批量保存明细
     */
    void batchSave(List<SmsSendTaskItem> items);

    /**
     * 批量更新状态
     */
    void batchUpdateStatus(List<Long> ids, String status, String errorMsg);

    /**
     * 统计各状态数量
     */
    int countByStatus(Long taskId, String status);
}
