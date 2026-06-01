package com.pharmacy.controller;

import com.pharmacy.service.StockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/stock")
public class StockController {

    @Autowired
    private StockService stockService;

    @GetMapping("/list")
    public String list(@RequestParam(defaultValue = "1") int pageNum,
                       @RequestParam(defaultValue = "10") int pageSize,
                       @RequestParam(defaultValue = "") String keyword,
                       @RequestParam(defaultValue = "false") boolean lowStockOnly,
                       Model model) {
        model.addAttribute("page", stockService.page(pageNum, pageSize, keyword, lowStockOnly));
        model.addAttribute("keyword", keyword);
        model.addAttribute("lowStockOnly", lowStockOnly);
        return "stock/list";
    }

    /**
     * 更新库存阈值
     */
    @PostMapping("/threshold")
    public String updateThreshold(@RequestParam Integer drugId,
                                   @RequestParam Integer minThreshold,
                                   @RequestParam Integer maxThreshold,
                                   RedirectAttributes redirectAttributes) {
        stockService.updateThreshold(drugId, minThreshold, maxThreshold);
        redirectAttributes.addFlashAttribute("success", "库存阈值更新成功！");
        return "redirect:/stock/list";
    }

    /**
     * 库存盘点
     */
    @PostMapping("/check")
    public String check(@RequestParam Integer drugId,
                        @RequestParam Integer actualQuantity,
                        RedirectAttributes redirectAttributes) {
        stockService.checkStock(drugId, actualQuantity);
        redirectAttributes.addFlashAttribute("success", "库存盘点完成！");
        return "redirect:/stock/list";
    }
}
