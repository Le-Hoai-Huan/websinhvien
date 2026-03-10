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

import com.example.lehoaihuan.Service.LopService;
import com.example.lehoaihuan.entity.Lop;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/lop")
public class LopController {
    @Autowired
    private LopService lopService;

    @GetMapping
    public String showAllLop(Model model,
                            @RequestParam(defaultValue = "0") int page,
                            @RequestParam(defaultValue = "10") int size,
                            @RequestParam(required = false) String keyword) {
        Page<Lop> lopPage;
        
        if (keyword != null && !keyword.trim().isEmpty()) {
            lopPage = lopService.searchLop(keyword, PageRequest.of(page, size));
        } else {
            lopPage = lopService.getAllLop(PageRequest.of(page, size));
        }
        
        model.addAttribute("dsLop", lopPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", lopPage.getTotalPages());
        model.addAttribute("totalItems", lopPage.getTotalElements());
        model.addAttribute("keyword", keyword);
        
        return "lop/list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("lop", new Lop());
        return "lop/add";
    }

    @PostMapping("/add")
    public String addLop(@Valid @ModelAttribute("lop") Lop lop, BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "lop/add";
        }
        lopService.addLop(lop);
        return "redirect:/lop";
    }

    @GetMapping("/update/{id}")
    public String showUpdateForm(@PathVariable("id") Integer id, Model model) {
        Lop lop = lopService.getLopById(id);
        if (lop == null) {
            return "redirect:/lop";
        }
        model.addAttribute("lop", lop);
        return "lop/update";
    }

    @PostMapping("/update")
    public String updateLop(@Valid @ModelAttribute("lop") Lop lop, BindingResult result, Model model) {
        if (result.hasErrors()) {
            return "lop/update";
        }
        lopService.updateLop(lop);
        return "redirect:/lop";
    }

    @GetMapping("/delete/{id}")
    public String deleteLop(@PathVariable Integer id) {
        lopService.deleteLop(id);
        return "redirect:/lop";
    }
}

