package com.shumi365.digital.biz.sms.send.job;

import cn.hutool.core.date.DateUtil;
import lombok.extern.slf4j.Slf4j;
import org.quartz.DisallowConcurrentExecution;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.springframework.scheduling.quartz.QuartzJobBean;
import org.springframework.stereotype.Component;

/**
 * 短信定时发送Job
 *
 * 通过Quartz定时触发，从JobDataMap中获取taskId，调用异步发送服务
 */
@Slf4j
@Component
@DisallowConcurrentExecution
public class SmsScheduleSendJob extends QuartzJobBean {

    @Override
    protected void executeInternal(JobExecutionContext context) throws JobExecutionException {
        String taskId = context.getJobDetail().getJobDataMap().getString("taskId");
        log.info("===== 定时短信任务触发 ===== taskId={}, time={}", taskId, DateUtil.now());

        if (null == taskId || "0".equals(taskId)) {
            log.warn("定时短信任务触发失败: taskId为空");
            return;
        }

        try {
            Long taskLong = Long.parseLong(taskId);
            // TODO: 后续接入异步发送
            log.info("===== 定时短信任务触发(待接入发送逻辑) ===== taskId={}", taskId);
        } catch (Exception e) {
            log.error("定时短信任务执行异常, taskId={}", taskId, e);
            throw new JobExecutionException(e.getMessage(), e);
        }
    }
}
