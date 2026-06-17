package com.mealfind.mealfind.controller;

import com.mealfind.mealfind.model.DnevniUnos;
import com.mealfind.mealfind.model.Korisnik;
import com.mealfind.mealfind.service.DnevniUnosService;
import com.mealfind.mealfind.service.ReceptService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;
import java.time.LocalDate;
import com.mealfind.mealfind.model.NutritivneVrijednosti;

@Controller
@RequestMapping("/dnevnik")
public class DnevniUnosController {

    @Autowired
    private DnevniUnosService dnevniUnosService;

    @Autowired
    private ReceptService receptService;

    @GetMapping
    public String dnevnik(HttpSession session, Model model) {
        Korisnik korisnik = (Korisnik) session.getAttribute("korisnik");
        if (korisnik == null) return "redirect:/prijava";

        LocalDate danas = LocalDate.now();
        var unosi = dnevniUnosService.getByKorisnikAndDatum(korisnik.getId(), danas);
        NutritivneVrijednosti nutritive = dnevniUnosService.izracunajNutritiveVrijednosti(korisnik.getId(), danas);

        model.addAttribute("unosi", unosi);
        model.addAttribute("nutritive", nutritive);
        model.addAttribute("danas", danas);
        model.addAttribute("recepti", receptService.getAll());
        return "dnevnik/index";
    }

    @PostMapping("/dodaj-recept")
    public String dodajRecept(@RequestParam Long receptId, HttpSession session) {
        Korisnik korisnik = (Korisnik) session.getAttribute("korisnik");
        if (korisnik == null) return "redirect:/prijava";

        DnevniUnos unos = new DnevniUnos();
        unos.setKorisnik(korisnik);
        unos.setDatum(LocalDate.now());
        receptService.getById(receptId).ifPresent(unos::setRecept);
        dnevniUnosService.save(unos);
        return "redirect:/dnevnik";
    }

    @PostMapping("/dodaj-rucno")
    public String dodajRucno(@RequestParam String naziv,
                             @RequestParam Integer kalorije,
                             @RequestParam(required = false) Integer proteini,
                             HttpSession session) {
        Korisnik korisnik = (Korisnik) session.getAttribute("korisnik");
        if (korisnik == null) return "redirect:/prijava";

        DnevniUnos unos = new DnevniUnos();
        unos.setKorisnik(korisnik);
        unos.setDatum(LocalDate.now());
        unos.setNazivRucnogUnosa(naziv);
        unos.setKalorijevRucno(kalorije);
        unos.setProteiniRucno(proteini);
        dnevniUnosService.save(unos);
        return "redirect:/dnevnik";
    }

    @PostMapping("/obrisi/{id}")
    public String obrisi(@PathVariable Long id, HttpSession session) {
        Korisnik korisnik = (Korisnik) session.getAttribute("korisnik");
        if (korisnik == null) return "redirect:/prijava";
        dnevniUnosService.delete(id);
        return "redirect:/dnevnik";
    }
}
