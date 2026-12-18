package com.example.ferdinandndegbe_420_0ss_oq_projfinal.Modele;

public class Plat {
    private String nom;
    private String prix;
    private int image;

    public Plat(String nom, String prix, int image) {
        this.nom = nom;
        this.prix = prix;
        this.image = image;
    }

    public String getNom() {
        return nom;
    }

    public String getPrix() {
        return prix;
    }

    public int getImage() {
        return image;
    }
}
