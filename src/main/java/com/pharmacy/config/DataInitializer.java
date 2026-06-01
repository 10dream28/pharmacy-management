package com.pharmacy.config;

import com.pharmacy.entity.User;
import com.pharmacy.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

/**
 * 数据初始化器
 * 在应用启动时初始化管理员账号（使用正确的BCrypt密码）
 */
@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserMapper userMapper;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @Override
    public void run(String... args) {
        // 检查admin用户是否存在
        User admin = userMapper.selectByUsername("admin");
        if (admin != null) {
            // 重置admin密码为正确BCrypt编码的 "admin123"
            admin.setPassword(passwordEncoder.encode("admin123"));
            userMapper.updateById(admin);
            System.out.println("[DataInitializer] Admin password has been reset to: admin123");
        }

        // 检查zhangsan用户是否存在，重置密码
        User zhangsan = userMapper.selectByUsername("zhangsan");
        if (zhangsan != null) {
            zhangsan.setPassword(passwordEncoder.encode("user123"));
            userMapper.updateById(zhangsan);
            System.out.println("[DataInitializer] zhangsan password has been reset to: user123");
        }
    }
}
