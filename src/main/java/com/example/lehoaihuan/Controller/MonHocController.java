package com.example.lehoaihuan.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.lehoaihuan.Service.MonHocService;
import com.example.lehoaihuan.entity.MonHoc;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/monHoc")
public class MonHocController {

    @Autowired
    private MonHocService monHocService;

    @GetMapping
    public String showAllMonHoc(Model model,
                                @RequestParam(defaultValue = "0") int page,
                                @RequestParam(defaultValue = "10") int size,
                                @RequestParam(required = false) String keyword) {
        Page<MonHoc> monHocPage;
        
        if (keyword != null && !keyword.trim().isEmpty()) {
            monHocPage = monHocService.searchMonHoc(keyword, PageRequest.of(page, size));
        } else {
            monHocPage = monHocService.getAllMonHoc(PageRequest.of(page, size));
        }
        
        model.addAttribute("dsMon", monHocPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", monHocPage.getTotalPages());
        model.addAttribute("totalItems", monHocPage.getTotalElements());
        model.addAttribute("keyword", keyword);
        
        return "monHoc/list";
    }

    @GetMapping("/add")
    public String showMonHocForm(Model model) {
        model.addAttribute("monHoc", new MonHoc());
        return "monHoc/add";
    }

    @PostMapping("/add")
    public String addMonHoc(@Valid @ModelAttribute("monHoc") MonHoc monHoc, BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "monHoc/add";
        }
        monHocService.addMonHoc(monHoc);
        return "redirect:/monHoc";
    }

    @GetMapping("/update/{id}")
    public String showUpdateForm(@PathVariable("id") String id, Model model) {
        MonHoc monHoc = monHocService.getMonHocById(id);
        if (monHoc == null) {
            return "redirect:/monHoc";
        }
        model.addAttribute("monHoc", monHoc);
        return "monHoc/update";
    }

    @PostMapping("/update")
    public String updateMonHoc(@Valid @ModelAttribute("monHoc") MonHoc monHoc, BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "monHoc/update";
        }
        monHocService.updateMonHoc(monHoc);
        return "redirect:/monHoc";
    }

    @GetMapping("/delete/{id}")
    public String deleteMonHoc(@PathVariable String id) {
        monHocService.deleteMonHoc(id);
        return "redirect:/monHoc";
    }

}
