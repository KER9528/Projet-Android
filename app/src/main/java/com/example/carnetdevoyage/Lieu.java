package com.example.carnetdevoyage;

import android.content.res.Resources;

import java.util.ArrayList;

public class Lieu {

    private final String nom;
    private final String pays;
    private final String description;
    private final int note;
    private final int imageResId;

    public Lieu(String nom, String pays, String description, int note, int imageResId) {
        this.nom = nom;
        this.pays = pays;
        this.description = description;
        this.note = note;
        this.imageResId = imageResId;
    }

    public String getNom() {
        return nom;
    }

    public String getPays() {
        return pays;
    }

    public String getDescription() {
        return description;
    }

    public int getNote() {
        return note;
    }

    public int getImageResId() {
        return imageResId;
    }

    public static ArrayList<Lieu> creerExemples(Resources ressources) {
        ArrayList<Lieu> lieux = new ArrayList<>();
        lieux.add(lireExemple(ressources, R.array.exemple_tour_eiffel, 5));
        lieux.add(lireExemple(ressources, R.array.exemple_colisee, 4));
        lieux.add(lireExemple(ressources, R.array.exemple_sagrada_familia, 5));
        lieux.add(lireExemple(ressources, R.array.exemple_mont_fuji, 5));
        lieux.add(lireExemple(ressources, R.array.exemple_chutes_ekom, 4));
        return lieux;
    }

    private static Lieu lireExemple(Resources ressources, int exempleId, int note) {
        String[] textes = ressources.getStringArray(exempleId);
        return new Lieu(textes[0], textes[1], textes[2], note,
                android.R.drawable.ic_menu_gallery);
    }
}