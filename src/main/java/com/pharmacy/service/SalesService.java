package com.pharmacy.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.pharmacy.common.PageResult;
import com.pharmacy.entity.Sales;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

/**
 * 销售服务接口（核心日常事件管理）
 */
public interface SalesService extends IService<Sales> {

    /**
     * 分页查询销售记录
     */
    PageResult<Sales> page(int pageNum, int pageSize, String keyword,
                            LocalDate startDate, LocalDate endDate);

    /**
     * 新增销售单（自动扣减库存）
     */
    boolean addSales(Sales sales, String operator);

    /**
     * 删除销售单（库存回滚）
     */
    boolean deleteSales(Integer id);

    /**
     * 销售详情
     */
    Sales getDetail(Integer id);

    /**
     * 今日销售统计
     */
    Map<String, Object> getTodayStats();

    /**
     * 近7天销售趋势
     */
    List<Map<String, Object>> getWeeklyTrend();
}
