package com.shumi365.digital;

import de.codecentric.boot.admin.server.config.EnableAdminServer;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.scheduling.annotation.EnableAsync;

/**
 * @author qun
 */
@SpringBootApplication
// 启用缓存
@EnableCaching
// 启用异步
@EnableAsync
// 启用Admin监控
@EnableAdminServer
public class DigitalWebUnitApplication {

    public static void main(String[] args) {
        SpringApplication.run(DigitalWebUnitApplication.class, args);
    }
}
