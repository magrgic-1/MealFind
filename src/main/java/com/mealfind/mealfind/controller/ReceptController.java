package com.mealfind.mealfind.controller;

import com.mealfind.mealfind.model.Recept;
import com.mealfind.mealfind.service.KategorijaService;
import com.mealfind.mealfind.service.ReceptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/recepti")
public class ReceptController {

    @Autowired
    private ReceptService receptService;

    @Autowired
    private KategorijaService kategorijaService;

    @GetMapping
    public String lista(@RequestParam(required = false) String pretraga,
                        @RequestParam(required = false) String sastojak,
                        @RequestParam(required = false) Long kategorijaId,
                        @RequestParam(required = false) String tipJela,
                        Model model) {
        if (pretraga != null && !pretraga.isEmpty()) {
            model.addAttribute("recepti", receptService.searchByNaziv(pretraga));

        } else if (sastojak != null && !sastojak.isEmpty()) {
            model.addAttribute("recepti", receptService.searchByViseSastojaka(sastojak));

        } else if (kategorijaId != null && tipJela != null && !tipJela.isEmpty()) {
            model.addAttribute("recepti",
                    receptService.getByKategorijaAndTipJela(kategorijaId, tipJela));

        } else if (kategorijaId != null) {
            model.addAttribute("recepti", receptService.getByKategorija(kategorijaId));

        } else {
            model.addAttribute("recepti", receptService.getAll());
        }
        model.addAttribute("kategorije", kategorijaService.getAll());
        model.addAttribute("pretraga", pretraga);
        model.addAttribute("sastojak", sastojak);
        model.addAttribute("tipJela", tipJela);
        return "recepti/lista";
    }

    @GetMapping("/{id}")
    public String detalji(@PathVariable Long id, Model model) {
        receptService.getById(id).ifPresent(r -> model.addAttribute("recept", r));
        return "recepti/detalji";
    }

    @GetMapping("/novi")
    public String noviForma(Model model) {
        model.addAttribute("recept", new Recept());
        model.addAttribute("kategorije", kategorijaService.getAll());
        return "recepti/forma";
    }

    @PostMapping("/spremi")
    public String spremi(@ModelAttribute Recept recept) {
        receptService.save(recept);
        return "redirect:/recepti";
    }

    @GetMapping("/uredi/{id}")
    public String urediForma(@PathVariable Long id, Model model) {
        receptService.getById(id).ifPresent(r -> model.addAttribute("recept", r));
        model.addAttribute("kategorije", kategorijaService.getAll());
        return "recepti/forma";
    }

    @PostMapping("/obrisi/{id}")
    public String obrisi(@PathVariable Long id) {
        receptService.delete(id);
        return "redirect:/recepti";
    }
}
