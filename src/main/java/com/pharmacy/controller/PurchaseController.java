package com.pharmacy.controller;

import com.pharmacy.entity.Drug;
import com.pharmacy.entity.Purchase;
import com.pharmacy.service.DrugService;
import com.pharmacy.service.PurchaseService;
import com.pharmacy.service.SupplierService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/purchase")
public class PurchaseController {

    @Autowired
    private PurchaseService purchaseService;

    @Autowired
    private SupplierService supplierService;

    @Autowired
    private DrugService drugService;

    @GetMapping("/list")
    public String list(@RequestParam(defaultValue = "1") int pageNum,
                       @RequestParam(defaultValue = "10") int pageSize,
                       @RequestParam(defaultValue = "") String keyword,
                       Model model) {
        model.addAttribute("page", purchaseService.page(pageNum, pageSize, keyword));
        model.addAttribute("keyword", keyword);
        return "purchase/list";
    }

    @GetMapping("/add")
    public String addPage(Model model) {
        model.addAttribute("purchase", new Purchase());
        model.addAttribute("suppliers", supplierService.findAll());
        model.addAttribute("drugs", drugService.findAllWithStock());
        return "purchase/form";
    }

    @PostMapping("/add")
    public String add(Purchase purchase, RedirectAttributes redirectAttributes) {
        try {
            purchaseService.addPurchase(purchase);
            redirectAttributes.addFlashAttribute("success", "采购单创建成功！");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "创建失败：" + e.getMessage());
        }
        return "redirect:/purchase/list";
    }

    /**
     * 确认入库
     */
    @GetMapping("/instock/{id}")
    public String instock(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        try {
            if (purchaseService.confirmStockIn(id)) {
                redirectAttributes.addFlashAttribute("success", "入库成功！");
            } else {
                redirectAttributes.addFlashAttribute("error", "入库失败，请检查采购单状态！");
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "入库失败：" + e.getMessage());
        }
        return "redirect:/purchase/list";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        try {
            purchaseService.deletePurchase(id);
            redirectAttributes.addFlashAttribute("success", "采购单删除成功！");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "删除失败：" + e.getMessage());
        }
        return "redirect:/purchase/list";
    }
}
