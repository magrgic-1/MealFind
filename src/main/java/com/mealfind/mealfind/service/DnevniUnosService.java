package com.mealfind.mealfind.service;

import com.mealfind.mealfind.model.DnevniUnos;
import com.mealfind.mealfind.repository.DnevniUnosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import com.mealfind.mealfind.model.NutritivneVrijednosti;

@Service
public class DnevniUnosService {

    @Autowired
    private DnevniUnosRepository dnevniUnosRepository;

    public List<DnevniUnos> getByKorisnikAndDatum(Long korisnikId, LocalDate datum) {
        return dnevniUnosRepository.findByKorisnikIdAndDatum(korisnikId, datum);
    }

    public Optional<DnevniUnos> getById(Long id) {
        return dnevniUnosRepository.findById(id);
    }

    public DnevniUnos save(DnevniUnos dnevniUnos) {
        return dnevniUnosRepository.save(dnevniUnos);
    }

    public void delete(Long id) {
        dnevniUnosRepository.deleteById(id);
    }

    public int ukupnoKalorije(Long korisnikId, LocalDate datum) {
        List<DnevniUnos> unosi = dnevniUnosRepository.findByKorisnikIdAndDatum(korisnikId, datum);
        return unosi.stream()
                .mapToInt(u -> {
                    if (u.getRecept() != null && u.getRecept().getKalorije() != null) {
                        return u.getRecept().getKalorije();
                    } else if (u.getKalorijevRucno() != null) {
                        return u.getKalorijevRucno();
                    }
                    return 0;
                })
                .sum();
    }
    // za ppt
    public NutritivneVrijednosti izracunajNutritiveVrijednosti(Long korisnikId, LocalDate datum) {
        List<DnevniUnos> unosi = dnevniUnosRepository.findByKorisnikIdAndDatum(korisnikId, datum);

        int kalorije = unosi.stream()
                .mapToInt(u -> {
                    if (u.getRecept() != null && u.getRecept().getKalorije() != null)
                        return u.getRecept().getKalorije();
                    else if (u.getKalorijevRucno() != null)
                        return u.getKalorijevRucno();
                    return 0;
                }).sum();

        int proteini = unosi.stream()
                .mapToInt(u -> {
                    if (u.getRecept() != null && u.getRecept().getProteini() != null)
                        return u.getRecept().getProteini();
                    else if (u.getProteiniRucno() != null)
                        return u.getProteiniRucno();
                    return 0;
                }).sum();

        int ugljikohidrati = unosi.stream()
                .mapToInt(u -> {
                    if (u.getRecept() != null && u.getRecept().getUgljikohidrati() != null)
                        return u.getRecept().getUgljikohidrati();
                    return 0;
                }).sum();

        return new NutritivneVrijednosti(kalorije, proteini, ugljikohidrati);
    }
}