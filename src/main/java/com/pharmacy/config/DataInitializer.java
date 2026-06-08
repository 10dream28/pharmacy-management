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
        // 仅在admin用户不存在时创建（首次启动），避免每次重启都重置密码
        User admin = userMapper.selectByUsername("admin");
        if (admin == null) {
            admin = new User();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setRealName("系统管理员");
            admin.setRole("admin");
            admin.setPhone("13800000001");
            admin.setStatus(1);
            userMapper.insert(admin);
            System.out.println("[DataInitializer] Admin account created (admin / admin123)");
        }

        // 仅在zhangsan用户不存在时创建
        User zhangsan = userMapper.selectByUsername("zhangsan");
        if (zhangsan == null) {
            zhangsan = new User();
            zhangsan.setUsername("zhangsan");
            zhangsan.setPassword(passwordEncoder.encode("user123"));
            zhangsan.setRealName("张三");
            zhangsan.setRole("operator");
            zhangsan.setPhone("13800000002");
            zhangsan.setStatus(1);
            userMapper.insert(zhangsan);
            System.out.println("[DataInitializer] Operator account created (zhangsan / user123)");
        }
    }
}
