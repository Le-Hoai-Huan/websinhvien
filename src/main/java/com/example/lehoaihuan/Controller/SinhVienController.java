package com.example.lehoaihuan.Controller;

import java.util.List;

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

import com.example.lehoaihuan.Service.LopService;
import com.example.lehoaihuan.Service.SinhVienService;
import com.example.lehoaihuan.entity.Lop;
import com.example.lehoaihuan.entity.SinhVien;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/sinhVien")
public class SinhVienController {

    @Autowired
    private SinhVienService sinhVienService;

    @Autowired
    private LopService lopService;

    @GetMapping
    public String showAllSinhVien(Model model,
                                  @RequestParam(defaultValue = "0") int page,
                                  @RequestParam(defaultValue = "10") int size,
                                  @RequestParam(required = false) String keyword) {
        Page<SinhVien> sinhVienPage;
        
        if (keyword != null && !keyword.trim().isEmpty()) {
            sinhVienPage = sinhVienService.searchSinhVien(keyword, PageRequest.of(page, size));
        } else {
            sinhVienPage = sinhVienService.getAllSinhVien(PageRequest.of(page, size));
        }
        
        model.addAttribute("dsSinhVien", sinhVienPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", sinhVienPage.getTotalPages());
        model.addAttribute("totalItems", sinhVienPage.getTotalElements());
        model.addAttribute("keyword", keyword);
        
        return "sinhVien/list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("sinhVien", new SinhVien());
        List<Lop> dsLop = lopService.getAllLop();
        model.addAttribute("dsLop", dsLop);
        return "sinhVien/add";
    }

    @PostMapping("/add")
    public String addSinhVien(@Valid @ModelAttribute("sinhVien") SinhVien sinhVien, 
                             BindingResult result, Model model) {
        if (result.hasErrors()) {
            List<Lop> dsLop = lopService.getAllLop();
            model.addAttribute("dsLop", dsLop);
            return "sinhVien/add";
        }
        sinhVienService.addSinhVien(sinhVien);
        return "redirect:/sinhVien";
    }

    @GetMapping("/update/{mssv}")
    public String showUpdateForm(@PathVariable("mssv") String mssv, Model model) {
        SinhVien sinhVien = sinhVienService.getSinhVienById(mssv);
        if (sinhVien == null) {
            return "redirect:/sinhVien";
        }
        model.addAttribute("sinhVien", sinhVien);
        List<Lop> dsLop = lopService.getAllLop();
        model.addAttribute("dsLop", dsLop);
        return "sinhVien/update";
    }

    @PostMapping("/update")
    public String updateSinhVien(@Valid @ModelAttribute("sinhVien") SinhVien sinhVien, 
                                BindingResult result, Model model) {
        if (result.hasErrors()) {
            List<Lop> dsLop = lopService.getAllLop();
            model.addAttribute("dsLop", dsLop);
            return "sinhVien/update";
        }
        sinhVienService.updateSinhVien(sinhVien);
        return "redirect:/sinhVien";
    }

    @GetMapping("/delete/{mssv}")
    public String deleteSinhVien(@PathVariable String mssv) {
        sinhVienService.deleteSinhVien(mssv);
        return "redirect:/sinhVien";
    }
}
