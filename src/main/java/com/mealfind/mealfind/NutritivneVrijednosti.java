package com.mealfind.mealfind.model;

public class NutritivneVrijednosti {
    private int ukupnoKalorije;
    private int ukupnoProteini;
    private int ukupnoUgljikohidrati;

    public NutritivneVrijednosti(int ukupnoKalorije, int ukupnoProteini, int ukupnoUgljikohidrati) {
        this.ukupnoKalorije = ukupnoKalorije;
        this.ukupnoProteini = ukupnoProteini;
        this.ukupnoUgljikohidrati = ukupnoUgljikohidrati;
    }

    public int getUkupnoKalorije() { return ukupnoKalorije; }
    public int getUkupnoProteini() { return ukupnoProteini; }
    public int getUkupnoUgljikohidrati() { return ukupnoUgljikohidrati; }
}