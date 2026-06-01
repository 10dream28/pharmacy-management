package com.pharmacy.controller;

import com.pharmacy.service.SalesService;
import com.pharmacy.service.StockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * 首页/仪表盘控制器
 */
@Controller
public class IndexController {

    @Autowired
    private SalesService salesService;

    @Autowired
    private StockService stockService;

    @GetMapping({"/", "/index"})
    public String index(Model model) {
        // 今日销售统计
        var todayStats = salesService.getTodayStats();
        model.addAttribute("todayOrderCount", todayStats.get("order_count"));
        model.addAttribute("todayAmount", todayStats.get("total_amount"));

        // 近7天销售趋势
        model.addAttribute("weeklyTrend", salesService.getWeeklyTrend());

        // 低库存预警数量
        model.addAttribute("lowStockCount", stockService.countLowStock());

        // 低库存列表
        model.addAttribute("lowStockList", stockService.findLowStockList());

        return "index";
    }
}
