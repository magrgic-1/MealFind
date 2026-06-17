package com.mealfind.mealfind.model;

import jakarta.persistence.*;
        import java.util.List;

@Entity
@Table(name = "kategorija")
public class Kategorija {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String naziv;

    private String opis;

    @OneToMany(mappedBy = "kategorija", cascade = CascadeType.ALL)
    private List<Recept> recepti;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNaziv() { return naziv; }
    public void setNaziv(String naziv) { this.naziv = naziv; }

    public String getOpis() { return opis; }
    public void setOpis(String opis) { this.opis = opis; }

    public List<Recept> getRecepti() { return recepti; }
    public void setRecepti(List<Recept> recepti) { this.recepti = recepti; }
}