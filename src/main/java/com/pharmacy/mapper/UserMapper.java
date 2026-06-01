package com.pharmacy.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.pharmacy.entity.User;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * 用户 Mapper 接口
 */
public interface UserMapper extends BaseMapper<User> {

    /**
     * 根据用户名查询用户（登录验证）
     */
    @Select("SELECT * FROM `user` WHERE username = #{username}")
    User selectByUsername(@Param("username") String username);

    /**
     * 分页查询用户
     */
    @Select("<script>" +
            "SELECT * FROM `user` WHERE 1=1 " +
            "<if test='keyword != null and keyword != \"\"'>" +
            "   AND (username LIKE CONCAT('%', #{keyword}, '%') " +
            "   OR real_name LIKE CONCAT('%', #{keyword}, '%')) " +
            "</if>" +
            "ORDER BY create_time DESC" +
            "</script>")
    IPage<User> selectPageWithKeyword(Page<User> page, @Param("keyword") String keyword);
}
