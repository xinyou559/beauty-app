package com.beauty;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 多商户美容SaaS平台 - 应用启动类
 *
 * @author 后端开发团队
 * @version 1.0.0
 */
@SpringBootApplication
@MapperScan("com.beauty.mapper")
public class BeautyApplication {

    /**
     * 应用主入口
     *
     * @param args 命令行参数
     */
    public static void main(String[] args) {
        SpringApplication.run(BeautyApplication.class, args);
    }
}
