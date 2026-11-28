package com.shumi365.digital.biz.sms.send.service;

import com.shumi365.digital.biz.sms.send.domain.dto.SmsSendTaskAddDTO;
import com.shumi365.digital.biz.sms.send.domain.dto.SmsTestSendDTO;
import com.shumi365.digital.biz.sms.send.domain.entity.SmsSendTask;
import com.shumi365.digital.biz.sms.send.domain.query.SmsSendTaskPageQuery;
import com.shumi365.digital.biz.sms.send.domain.vo.SmsSendTaskVO;
import com.shumi365.digital.core.base.BaseService;
import com.shumi365.digital.core.common.domain.vo.PageVo;

public interface ISmsSendTaskService extends BaseService<SmsSendTask> {

    /**
     * 分页查询任务列表
     */
    PageVo<SmsSendTask> listByPage(SmsSendTaskPageQuery pageQuery);

    /**
     * 任务详情
     */
    SmsSendTaskVO detail(Long id);

    /**
     * 创建群发任务
     */
    Long create(SmsSendTaskAddDTO addDTO, Long customerId);

    /**
     * 取消任务
     */
    void cancel(Long id);

    /**
     * 暂停定时任务
     */
    void pause(Long id);

    /**
     * 恢复定时任务
     */
    void resume(Long id);

    /**
     * 删除任务
     */
    void delete(Long[] ids);

    /**
     * 重试失败的明细
     */
    void retryFailedItems(Long taskId);

    /**
     * 更新任务最终状态
     */
    void updateFinalStatus(Long taskId);

    /**
     * 测试发送(仅保存数据)
     */
    String testSendDirect(SmsTestSendDTO dto);
}
