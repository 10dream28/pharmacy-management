package com.pharmacy.controller;

import com.pharmacy.entity.Drug;
import com.pharmacy.entity.Sales;
import com.pharmacy.entity.User;
import com.pharmacy.service.DrugService;
import com.pharmacy.service.SalesService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;

/**
 * 销售管理控制器（核心日常事件管理）
 * 实现完整的"选药→开单→扣库存→记录"流程
 */
@Controller
@RequestMapping("/sales")
public class SalesController {

    @Autowired
    private SalesService salesService;

    @Autowired
    private DrugService drugService;

    /**
     * 销售列表
     */
    @GetMapping("/list")
    public String list(@RequestParam(defaultValue = "1") int pageNum,
                       @RequestParam(defaultValue = "10") int pageSize,
                       @RequestParam(defaultValue = "") String keyword,
                       @RequestParam(required = false) String startDate,
                       @RequestParam(required = false) String endDate,
                       Model model) {
        LocalDate start = (startDate != null && !startDate.isEmpty()) ? LocalDate.parse(startDate) : null;
        LocalDate end = (endDate != null && !endDate.isEmpty()) ? LocalDate.parse(endDate) : null;

        model.addAttribute("page", salesService.page(pageNum, pageSize, keyword, start, end));
        model.addAttribute("keyword", keyword);
        model.addAttribute("startDate", startDate);
        model.addAttribute("endDate", endDate);
        return "sales/list";
    }

    /**
     * 新增销售单页面
     */
    @GetMapping("/add")
    public String addPage(Model model) {
        model.addAttribute("sales", new Sales());
        // 获取所有药品（含库存信息）
        java.util.List<Drug> drugs = drugService.findAllWithStock();
        model.addAttribute("drugs", drugs);
        return "sales/form";
    }

    /**
     * 新增销售单（核心业务：扣库存+记录销售）
     */
    @PostMapping("/add")
    public String add(Sales sales, HttpSession session, RedirectAttributes redirectAttributes) {
        try {
            User loginUser = (User) session.getAttribute("loginUser");
            salesService.addSales(sales, loginUser.getRealName());
            redirectAttributes.addFlashAttribute("success", "销售单创建成功！单号：" + sales.getSalesNo());
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "销售失败：" + e.getMessage());
        }
        return "redirect:/sales/list";
    }

    /**
     * 销售详情
     */
    @GetMapping("/detail/{id}")
    public String detail(@PathVariable Integer id, Model model) {
        Sales sales = salesService.getDetail(id);
        model.addAttribute("sales", sales);
        return "sales/detail";
    }

    /**
     * 删除销售单（库存回滚）
     */
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        try {
            salesService.deleteSales(id);
            redirectAttributes.addFlashAttribute("success", "销售单已删除，库存已恢复！");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "删除失败：" + e.getMessage());
        }
        return "redirect:/sales/list";
    }
}
