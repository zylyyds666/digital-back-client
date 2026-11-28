package com.shumi365.digital.biz.sms.send.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;

/**
 * 短信发送专用异步线程池
 *
 * 与默认的 @Async 线程池隔离，避免短信大批量发送占用公共线程池
 */
@Configuration
public class AsyncSmsSendConfig {

    /**
     * 核心线程数: 4个(足够应对并发任务，不浪费资源)
     * 最大线程数: 8个(高峰期可扩展)
     * 队列容量: 200(缓冲任务)
     * 拒绝策略: CallerRunsPolicy(由调用线程执行，防止丢失)
     */
    @Bean("smsSendPool")
    public Executor smsSendPool() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        executor.setCorePoolSize(4);
        executor.setMaxPoolSize(8);
        executor.setQueueCapacity(200);
        executor.setThreadNamePrefix("sms-send-");
        executor.setKeepAliveSeconds(60);
        executor.setRejectedExecutionHandler(new ThreadPoolExecutor.CallerRunsPolicy());
        // 允许核心线程超时关闭
        executor.setAllowCoreThreadTimeOut(true);
        executor.initialize();
        return executor;
    }
}
