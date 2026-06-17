package com.mealfind.mealfind.controller;

import com.mealfind.mealfind.model.Kategorija;
import com.mealfind.mealfind.service.KategorijaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/kategorije")
public class KategorijaController {

    @Autowired
    private KategorijaService kategorijaService;

    @GetMapping
    public String lista(Model model) {
        model.addAttribute("kategorije", kategorijaService.getAll());
        return "kategorije/lista";
    }

    @GetMapping("/nova")
    public String novaForma(Model model) {
        model.addAttribute("kategorija", new Kategorija());
        return "kategorije/forma";
    }

    @PostMapping("/spremi")
    public String spremi(@ModelAttribute Kategorija kategorija) {
        kategorijaService.save(kategorija);
        return "redirect:/kategorije";
    }

    @GetMapping("/uredi/{id}")
    public String urediForma(@PathVariable Long id, Model model) {
        kategorijaService.getById(id).ifPresent(k -> model.addAttribute("kategorija", k));
        return "kategorije/forma";
    }

    @PostMapping("/obrisi/{id}")
    public String obrisi(@PathVariable Long id) {
        kategorijaService.delete(id);
        return "redirect:/kategorije";
    }
}