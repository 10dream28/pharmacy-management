package com.pharmacy.controller;

import com.pharmacy.entity.Supplier;
import com.pharmacy.service.SupplierService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/supplier")
public class SupplierController {

    @Autowired
    private SupplierService supplierService;

    @GetMapping("/list")
    public String list(@RequestParam(defaultValue = "1") int pageNum,
                       @RequestParam(defaultValue = "10") int pageSize,
                       @RequestParam(defaultValue = "") String keyword,
                       Model model) {
        model.addAttribute("page", supplierService.page(pageNum, pageSize, keyword));
        model.addAttribute("keyword", keyword);
        return "supplier/list";
    }

    @GetMapping("/add")
    public String addPage(Model model) {
        model.addAttribute("supplier", new Supplier());
        return "supplier/form";
    }

    @PostMapping("/add")
    public String add(Supplier supplier, RedirectAttributes redirectAttributes) {
        supplierService.addSupplier(supplier);
        redirectAttributes.addFlashAttribute("success", "供应商添加成功！");
        return "redirect:/supplier/list";
    }

    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable Integer id, Model model) {
        model.addAttribute("supplier", supplierService.getById(id));
        return "supplier/form";
    }

    @PostMapping("/edit")
    public String edit(Supplier supplier, RedirectAttributes redirectAttributes) {
        supplierService.updateSupplier(supplier);
        redirectAttributes.addFlashAttribute("success", "供应商更新成功！");
        return "redirect:/supplier/list";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id, RedirectAttributes redirectAttributes) {
        supplierService.deleteSupplier(id);
        redirectAttributes.addFlashAttribute("success", "供应商删除成功！");
        return "redirect:/supplier/list";
    }
}
