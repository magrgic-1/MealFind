package com.mealfind.mealfind.service;

import com.mealfind.mealfind.model.Kategorija;
import com.mealfind.mealfind.repository.KategorijaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class KategorijaService {

    @Autowired
    private KategorijaRepository kategorijaRepository;

    public List<Kategorija> getAll() {
        return kategorijaRepository.findAll();
    }

    public Optional<Kategorija> getById(Long id) {
        return kategorijaRepository.findById(id);
    }

    public Kategorija save(Kategorija kategorija) {
        return kategorijaRepository.save(kategorija);
    }

    public void delete(Long id) {
        kategorijaRepository.deleteById(id);
    }
}