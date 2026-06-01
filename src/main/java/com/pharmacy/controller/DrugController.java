package com.pharmacy.controller;

import com.pharmacy.entity.Drug;
import com.pharmacy.service.DrugService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * 药品管理控制器
 */
@Controller
@RequestMapping("/drug")
public class DrugController {

    @Autowired
    private DrugService drugService;

    /**
     * 药品列表页（分页+搜索）
     */
    @GetMapping("/list")
    public String list(@RequestParam(defaultValue = "1") int pageNum,
                       @RequestParam(defaultValue = "10") int pageSize,
                       @RequestParam(defaultValue = "") String keyword,
                       Model model) {
        var page = drugService.pageWithStock(pageNum, pageSize, keyword);
        model.addAttribute("page", page);
        model.addAttribute("keyword", keyword);
        return "drug/list";
    }

    /**
     * 新增药品页面
     */
    @GetMapping("/add")
    public String addPage(Model model) {
        model.addAttribute("drug", new Drug());
        return "drug/form";
    }

    /**
     * 新增药品保存
     */
    @PostMapping("/add")
    public String add(Drug drug, RedirectAttributes redirectAttributes) {
        try {
            drugService.addDrug(drug);
            redirectAttributes.addFlashAttribute("success", "药品添加成功！");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "添加失败：" + e.getMessage());
        }
        return "redirect:/drug/list";
    }

    /**
     * 编辑药品页面
     */
    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable Integer id, Model model) {
        Drug drug = drugService.getById(id);
        if (drug == null) {
            return "redirect:/drug/list";
        }
        model.addAttribute("drug", drug);
        return "drug/form";
    }

    /**
     * 编辑药品保存
     */
    @PostMapping("/edit")
    public String edit(Drug drug, RedirectAttributes redirectAttributes) {
        try {
            drugService.updateDrug(drug);
            redirectAttributes.addFlashAttribute("success", "药品更新成功！");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "更新失败：" + e.getMessage());
        }
        return "redirect:/drug/list";
    }

    /**
     * 删除药品
     */
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        try {
            drugService.deleteDrug(id);
            redirectAttributes.addFlashAttribute("success", "药品删除成功！");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "删除失败：" + e.getMessage());
        }
        return "redirect:/drug/list";
    }
}
