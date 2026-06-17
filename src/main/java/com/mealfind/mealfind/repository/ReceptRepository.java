package com.mealfind.mealfind.repository;

import com.mealfind.mealfind.model.Recept;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ReceptRepository extends JpaRepository<Recept, Long> {

    List<Recept> findByNazivContainingIgnoreCase(String naziv);

    List<Recept> findBySastojciContainingIgnoreCase(String sastojak);

    List<Recept> findByKategorijaId(Long kategorijaId);

    List<Recept> findByKategorijaIdAndTipJela(Long kategorijaId, String tipJela);
}