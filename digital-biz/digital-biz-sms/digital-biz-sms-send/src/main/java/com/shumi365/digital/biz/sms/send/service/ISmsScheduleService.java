package com.shumi365.digital.biz.sms.send.service;

/**
 * 短信定时任务调度服务(对接Quartz)
 */
public interface ISmsScheduleService {

    /**
     * 创建定时任务
     *
     * @param taskId 任务ID
     * @param scheduleType 定时类型
     * @param scheduledAt   单次定时时间
     * @param cronExpression Cron表达式
     * @param totalTimes     总次数
     */
    void createScheduleJob(Long taskId, String scheduleType,
                            java.util.Date scheduledAt, String cronExpression, Integer totalTimes);

    /**
     * 暂停定时任务
     *
     * @param taskId 任务ID
     */
    void pauseJob(Long taskId);

    /**
     * 恢复定时任务
     *
     * @param taskId 任务ID
     */
    void resumeJob(Long taskId);

    /**
     * 取消/删除定时任务
     *
     * @param taskId 任务ID
     */
    void cancelJob(Long taskId);

    /**
     * 立即触发一次定时任务
     *
     * @param taskId 任务ID
     */
    void triggerNow(Long taskId);
}
