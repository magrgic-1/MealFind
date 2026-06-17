package com.mealfind.mealfind.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "korisnik")
public class Korisnik {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String ime;

    private String prezime;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String lozinka;

    @OneToMany(mappedBy = "korisnik", cascade = CascadeType.ALL)
    private List<DnevniUnos> dnevniUnosi;

    // Getteri i setteri
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getIme() { return ime; }
    public void setIme(String ime) { this.ime = ime; }

    public String getPrezime() { return prezime; }
    public void setPrezime(String prezime) { this.prezime = prezime; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getLozinka() { return lozinka; }
    public void setLozinka(String lozinka) { this.lozinka = lozinka; }

    public List<DnevniUnos> getDnevniUnosi() { return dnevniUnosi; }
    public void setDnevniUnosi(List<DnevniUnos> dnevniUnosi) { this.dnevniUnosi = dnevniUnosi; }
}