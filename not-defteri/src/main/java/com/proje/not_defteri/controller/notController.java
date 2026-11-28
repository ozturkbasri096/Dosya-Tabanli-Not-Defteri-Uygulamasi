package com.proje.not_defteri.controller;

import com.proje.not_defteri.model.not;
import com.proje.not_defteri.service.notService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@Controller
public class notController {
    private final notService service;

    public notController(notService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String anaSayfa(Model model) throws IOException {
        model.addAttribute("notlar", service.notlariListele());
        model.addAttribute("yeniNot", new not());
        return "index";
    }

    @PostMapping("/ekle")
    public String notKaydet(@ModelAttribute not yeniNot) throws IOException {
        service.notEkle(yeniNot);
        return "redirect:/";
    }
}
