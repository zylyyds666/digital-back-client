package com.shumi365.digital.biz.sms.send.service.impl;

import cn.hutool.core.util.StrUtil;
import com.shumi365.digital.biz.sms.send.domain.entity.SmsSendTask;
import com.shumi365.digital.biz.sms.send.job.SmsScheduleSendJob;
import com.shumi365.digital.biz.sms.send.service.ISmsScheduleService;
import com.shumi365.digital.biz.sms.send.service.ISmsSendTaskService;
import lombok.extern.slf4j.Slf4j;
import org.quartz.*;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Date;

/**
 * 短信定时任务调度服务(对接Quartz)
 *
 * Job类: SmsScheduleSendJob (实现org.quartz.Job接口)
 */
@Slf4j
@Service
public class SmsScheduleServiceImpl implements ISmsScheduleService {

    private static final String JOB_GROUP = "SMS_SEND_GROUP";
    private static final String TRIGGER_GROUP = "SMS_SEND_TRIGGER_GROUP";
    private static final String JOB_DATA_KEY_TASK_ID = "taskId";

    @Resource
    private Scheduler scheduler;

    @Resource
    private ISmsSendTaskService taskService;

    @Override
    public void createScheduleJob(Long taskId, String scheduleType, Date scheduledAt,
                                    String cronExpression, Integer totalTimes) {
        try {
            String jobKey = buildJobKey(taskId);
            JobDetail jobDetail = JobBuilder.newJob(SmsScheduleSendJob.class)
                    .withIdentity(jobKey, JOB_GROUP)
                    .usingJobData(JOB_DATA_KEY_TASK_ID, taskId)
                    .build();

            Trigger trigger;
            if ("ONCE".equals(scheduleType)) {
                // 单次定时
                trigger = TriggerBuilder.newTrigger()
                        .withIdentity(buildTriggerKey(taskId), TRIGGER_GROUP)
                        .startAt(scheduledAt)
                        .build();
            } else if ("CRON".equals(scheduleType) && StrUtil.isNotBlank(cronExpression)) {
                // 循环定时(Cron表达式)
                trigger = TriggerBuilder.newTrigger()
                        .withIdentity(buildTriggerKey(taskId), TRIGGER_GROUP)
                        .withSchedule(CronScheduleBuilder.cronSchedule(cronExpression))
                        .build();
            } else {
                log.warn("不支持的调度类型, taskId={}, scheduleType={}", taskId, scheduleType);
                return;
            }

            scheduler.scheduleJob(jobDetail, trigger);

            // 更新任务表的jobKey和nextFireTime
            SmsSendTask task = taskService.getById(taskId);
            if (null != task) {
                task.setJobKey(jobKey);
                Date nextFireTime = scheduler.getTrigger(trigger.getKey()).getNextFireTime();
                task.setNextFireTime(nextFireTime);
                if (totalTimes != null && totalTimes > 0) {
                    task.setTotalTimes(totalTimes);
                }
                taskService.updateById(task);
            }

            log.info("创建定时发送任务成功, jobId={}, taskId={}, nextFireTime={}",
                    jobKey, taskId,
                    scheduler.getTrigger(trigger.getKey()) != null ? scheduler.getTrigger(trigger.getKey()).getNextFireTime() : null);

        } catch (SchedulerException e) {
            log.error("创建定时发送任务失败, taskId={}", taskId, e);
            throw new RuntimeException("创建定时任务失败: " + e.getMessage(), e);
        }
    }

    @Override
    public void pauseJob(Long taskId) {
        try {
            JobKey jobKey = new JobKey(buildJobKey(taskId), JOB_GROUP);
            if (scheduler.checkExists(jobKey)) {
                scheduler.pauseJob(jobKey);
                log.info("暂停定时任务成功, taskId={}", taskId);
            }
        } catch (SchedulerException e) {
            log.error("暂停定时任务失败, taskId={}", taskId, e);
        }
    }

    @Override
    public void resumeJob(Long taskId) {
        try {
            JobKey jobKey = new JobKey(buildJobKey(taskId), JOB_GROUP);
            if (scheduler.checkExists(jobKey)) {
                scheduler.resumeJob(jobKey);
                log.info("恢复定时任务成功, taskId={}", taskId);
            }
        } catch (SchedulerException e) {
            log.error("恢复定时任务失败, taskId={}", taskId, e);
        }
    }

    @Override
    public void cancelJob(Long taskId) {
        try {
            JobKey jobKey = new JobKey(buildJobKey(taskId), JOB_GROUP);
            if (scheduler.checkExists(jobKey)) {
                scheduler.deleteJob(jobKey);
                log.info("取消定时任务成功, taskId={}", taskId);
            }
        } catch (SchedulerException e) {
            log.error("取消定时任务失败, taskId={}", taskId, e);
        }
    }

    @Override
    public void triggerNow(Long taskId) {
        try {
            JobKey jobKey = new JobKey(buildJobKey(taskId), JOB_GROUP);
            if (scheduler.checkExists(jobKey)) {
                scheduler.triggerJob(jobKey);
                log.info("手动触发定时任务成功, taskId={}", taskId);
            }
        } catch (SchedulerException e) {
            log.error("手动触发定时任务失败, taskId={}", taskId, e);
        }
    }

    /**
     * 构建唯一的Job Key
     */
    private String buildJobKey(Long taskId) {
        return "sms_send_task_" + taskId;
    }

    private String buildTriggerKey(Long taskId) {
        return "sms_send_trigger_" + taskId;
    }
}
