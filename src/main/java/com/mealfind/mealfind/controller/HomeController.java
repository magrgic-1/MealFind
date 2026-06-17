package com.mealfind.mealfind.controller;

import com.mealfind.mealfind.service.KategorijaService;
import com.mealfind.mealfind.service.ReceptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @Autowired
    private KategorijaService kategorijaService;

    @Autowired
    private ReceptService receptService;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("kategorije", kategorijaService.getAll());
        model.addAttribute("recepti", receptService.getAll());
        return "index";
    }
}