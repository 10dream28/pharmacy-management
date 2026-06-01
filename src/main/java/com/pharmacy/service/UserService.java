package com.pharmacy.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.pharmacy.common.PageResult;
import com.pharmacy.entity.User;

/**
 * 用户服务接口
 */
public interface UserService extends IService<User> {

    PageResult<User> page(int pageNum, int pageSize, String keyword);

    User login(String username, String password);

    boolean addUser(User user);

    boolean updateUser(User user);

    boolean deleteUser(Integer id);

    boolean changePassword(Integer userId, String oldPassword, String newPassword);
}
