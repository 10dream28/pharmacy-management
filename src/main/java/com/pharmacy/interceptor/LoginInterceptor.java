package com.pharmacy.interceptor;

import com.pharmacy.entity.User;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * 登录 + 权限拦截器
 * 未登录 → 跳转登录页
 * 操作员 → 禁止访问管理功能（用户管理、供应商、采购、药品编辑等）
 */
@Component
public class LoginInterceptor implements HandlerInterceptor {

    /** 操作员只能访问这些路径前缀 */
    private static final String[] OPERATOR_ALLOWED = {
        "/index", "/sales", "/drug/list", "/stock/list", "/logout"
    };

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response,
                             Object handler) throws Exception {

        String uri = request.getRequestURI();

        // 放行静态资源和登录相关请求
        if (uri.contains("/login") || uri.contains("/css/") || uri.contains("/js/")
                || uri.contains("/images/") || uri.contains("/error") || uri.contains("/doLogin")) {
            return true;
        }

        // 检查登录
        HttpSession session = request.getSession();
        User loginUser = (User) session.getAttribute("loginUser");

        if (loginUser == null) {
            response.sendRedirect("/login");
            return false;
        }

        // 管理员拥有全部权限
        if (loginUser.isAdmin()) {
            return true;
        }

        // 操作员权限检查
        for (String allowed : OPERATOR_ALLOWED) {
            if (uri.startsWith(allowed)) {
                return true;
            }
        }

        // 操作员无权访问，重定向到首页并提示
        response.sendRedirect("/index?denied=1");
        return false;
    }
}
