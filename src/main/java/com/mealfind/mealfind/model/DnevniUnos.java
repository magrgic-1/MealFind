package com.mealfind.mealfind.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "dnevni_unos")
public class DnevniUnos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "korisnik_id")
    private Korisnik korisnik;

    @ManyToOne
    @JoinColumn(name = "recept_id")
    private Recept recept;

    private LocalDate datum;

    // Za ručni unos (kad jelo nije u aplikaciji)
    private String nazivRucnogUnosa;
    private Integer kalorijеRucno;
    private Integer proteiniRucno;

    // Getteri i setteri
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Korisnik getKorisnik() { return korisnik; }
    public void setKorisnik(Korisnik korisnik) { this.korisnik = korisnik; }

    public Recept getRecept() { return recept; }
    public void setRecept(Recept recept) { this.recept = recept; }

    public LocalDate getDatum() { return datum; }
    public void setDatum(LocalDate datum) { this.datum = datum; }

    public String getNazivRucnogUnosa() { return nazivRucnogUnosa; }
    public void setNazivRucnogUnosa(String nazivRucnogUnosa) { this.nazivRucnogUnosa = nazivRucnogUnosa; }

    public Integer getKalorijevRucno() { return kalorijеRucno; }
    public void setKalorijevRucno(Integer kalorijеRucno) { this.kalorijеRucno = kalorijеRucno; }

    public Integer getProteiniRucno() { return proteiniRucno; }
    public void setProteiniRucno(Integer proteiniRucno) { this.proteiniRucno = proteiniRucno; }
}