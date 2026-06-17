package com.mealfind.mealfind.service;

import com.mealfind.mealfind.model.Recept;
import com.mealfind.mealfind.repository.ReceptRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ReceptService {

    @Autowired
    private ReceptRepository receptRepository;

    public List<Recept> getAll() {
        return receptRepository.findAll();
    }

    public Optional<Recept> getById(Long id) {
        return receptRepository.findById(id);
    }

    public List<Recept> searchByNaziv(String naziv) {
        return receptRepository.findByNazivContainingIgnoreCase(naziv);
    }

    public List<Recept> searchBySastojak(String sastojak) {
        return receptRepository.findBySastojciContainingIgnoreCase(sastojak);
    }

    public List<Recept> getByKategorija(Long kategorijaId) {
        return receptRepository.findByKategorijaId(kategorijaId);
    }

    public List<Recept> getByKategorijaAndTipJela(Long kategorijaId, String tipJela) {
        return receptRepository.findByKategorijaIdAndTipJela(kategorijaId, tipJela);
    }

    public Recept save(Recept recept) {
        return receptRepository.save(recept);
    }

    public void delete(Long id) {
        receptRepository.deleteById(id);
    }

    public List<Recept> searchByViseSastojaka(String sastojci) {
        String[] pojmovi = sastojci.split(",");
        List<Recept> rezultati = receptRepository.findAll();
        for (String pojam : pojmovi) {
            String trimmed = pojam.trim();
            rezultati = rezultati.stream()
                    .filter(r -> r.getSastojci() != null &&
                            r.getSastojci().toLowerCase().contains(trimmed.toLowerCase()))
                    .collect(java.util.stream.Collectors.toList());
        }
        return rezultati;
    }
}
