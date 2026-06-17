package com.mealfind.mealfind.repository;

import com.mealfind.mealfind.model.DnevniUnos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface DnevniUnosRepository extends JpaRepository<DnevniUnos, Long> {

    List<DnevniUnos> findByKorisnikIdAndDatum(Long korisnikId, LocalDate datum);
}