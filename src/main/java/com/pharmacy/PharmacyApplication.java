package com.pharmacy;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 药房管理系统 - Spring Boot 启动类
 */
@SpringBootApplication
@MapperScan("com.pharmacy.mapper")
public class PharmacyApplication {

    public static void main(String[] args) {
        SpringApplication.run(PharmacyApplication.class, args);
        System.out.println("========================================");
        System.out.println("  药房管理系统启动成功!");
        System.out.println("  访问地址: http://localhost:9090");
        System.out.println("========================================");
    }
}
