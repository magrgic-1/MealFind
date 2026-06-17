package com.mealfind.mealfind.service;

import com.mealfind.mealfind.model.Korisnik;
import com.mealfind.mealfind.repository.KorisnikRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class KorisnikService {

    @Autowired
    private KorisnikRepository korisnikRepository;

    public List<Korisnik> getAll() {
        return korisnikRepository.findAll();
    }

    public Optional<Korisnik> getById(Long id) {
        return korisnikRepository.findById(id);
    }

    public Optional<Korisnik> getByEmail(String email) {
        return korisnikRepository.findByEmail(email);
    }

    public Korisnik save(Korisnik korisnik) {
        return korisnikRepository.save(korisnik);
    }

    public void delete(Long id) {
        korisnikRepository.deleteById(id);
    }

    public boolean existsByEmail(String email) {
        return korisnikRepository.findByEmail(email).isPresent();
    }
}