package com.mealfind.mealfind.model;

import jakarta.persistence.*;

@Entity
@Table(name = "recept")
public class Recept {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String naziv;

    @Column(length = 5000)
    private String opis;

    @Column(length = 5000)
    private String sastojci;

    @Column(length = 5000)
    private String upute;

    private Integer vrijemePripreme;
    private Integer kalorije;
    private Integer proteini;
    private Integer ugljikohidrati;
    private String slikaUrl;
    private String tipJela; // "PREDJELO", "GLAVNO_JELO", "DESERT"
    private Integer brojServiranja;

    @ManyToOne
    @JoinColumn(name = "kategorija_id")
    private Kategorija kategorija;

    // Getteri i setteri
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNaziv() { return naziv; }
    public void setNaziv(String naziv) { this.naziv = naziv; }

    public String getOpis() { return opis; }
    public void setOpis(String opis) { this.opis = opis; }

    public String getSastojci() { return sastojci; }
    public void setSastojci(String sastojci) { this.sastojci = sastojci; }

    public String getUpute() { return upute; }
    public void setUpute(String upute) { this.upute = upute; }

    public Integer getVrijemePripreme() { return vrijemePripreme; }
    public void setVrijemePripreme(Integer vrijemePripreme) { this.vrijemePripreme = vrijemePripreme; }

    public Integer getKalorije() { return kalorije; }
    public void setKalorije(Integer kalorije) { this.kalorije = kalorije; }

    public Integer getProteini() { return proteini; }
    public void setProteini(Integer proteini) { this.proteini = proteini; }

    public Integer getUgljikohidrati() { return ugljikohidrati; }
    public void setUgljikohidrati(Integer ugljikohidrati) { this.ugljikohidrati = ugljikohidrati; }

    public String getSlikaUrl() { return slikaUrl; }
    public void setSlikaUrl(String slikaUrl) { this.slikaUrl = slikaUrl; }

    public Kategorija getKategorija() { return kategorija; }
    public void setKategorija(Kategorija kategorija) { this.kategorija = kategorija; }

    public String getTipJela() { return tipJela; }
    public void setTipJela(String tipJela) { this.tipJela = tipJela; }

    public Integer getBrojServiranja() { return brojServiranja; }
    public void setBrojServiranja(Integer brojServiranja) { this.brojServiranja = brojServiranja; }

    private String izvorUrl;

    public String getIzvorUrl() { return izvorUrl; }
    public void setIzvorUrl(String izvorUrl) { this.izvorUrl = izvorUrl; }
}