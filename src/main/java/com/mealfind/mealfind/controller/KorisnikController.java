package com.mealfind.mealfind.controller;

import com.mealfind.mealfind.model.Korisnik;
import com.mealfind.mealfind.service.KorisnikService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;

@Controller
public class KorisnikController {

    @Autowired
    private KorisnikService korisnikService;

    @GetMapping("/registracija")
    public String registracijaForma(Model model) {
        model.addAttribute("korisnik", new Korisnik());
        return "korisnik/registracija";
    }

    @PostMapping("/registracija")
    public String registracija(@ModelAttribute Korisnik korisnik, Model model) {
        if (korisnikService.existsByEmail(korisnik.getEmail())) {
            model.addAttribute("greska", "Email već postoji!");
            return "korisnik/registracija";
        }
        korisnikService.save(korisnik);
        return "redirect:/?uspjesna=true";
    }

    @GetMapping("/registracija-uspjesna")
    public String registracijaUspjesna() {
        return "korisnik/uspjesna";
    }

    @GetMapping("/prijava")
    public String prijavaForma() {
        return "korisnik/prijava";
    }

    @PostMapping("/prijava")
    public String prijava(@RequestParam String email,
                          @RequestParam String lozinka,
                          HttpSession session,
                          Model model) {
        var korisnik = korisnikService.getByEmail(email);
        if (korisnik.isPresent() && korisnik.get().getLozinka().equals(lozinka)) {
            session.setAttribute("korisnik", korisnik.get());
            return "redirect:/";
        }
        model.addAttribute("greska", "Pogrešan email ili lozinka!");
        return "korisnik/prijava";
    }

    @GetMapping("/odjava")
    public String odjava(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }

    @GetMapping("/profil")
    public String profil(HttpSession session, Model model) {
        Korisnik korisnik = (Korisnik) session.getAttribute("korisnik");
        if (korisnik == null) return "redirect:/prijava";
        model.addAttribute("korisnik", korisnik);
        return "korisnik/profil";
    }
}