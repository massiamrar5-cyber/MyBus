package com.mybus.modele;

public class Campus {
    private int idCampus;
    private String nomCampus;
    private String adresse;
    private String ville;

    // Constructeur par défaut
    public Campus() {
    }

    // Constructeur avec paramètres
    public Campus(int idCampus, String nomCampus, String adresse, String ville) {
        this.idCampus = idCampus;
        this.nomCampus = nomCampus;
        this.adresse = adresse;
        this.ville = ville;
    }

    // Constructeur sans ID
    public Campus(String nomCampus, String adresse, String ville) {
        this.nomCampus = nomCampus;
        this.adresse = adresse;
        this.ville = ville;
    }

    // Getters et Setters
    public int getIdCampus() {
        return idCampus;
    }

    public void setIdCampus(int idCampus) {
        this.idCampus = idCampus;
    }

    public String getNomCampus() {
        return nomCampus;
    }

    public void setNomCampus(String nomCampus) {
        this.nomCampus = nomCampus;
    }

    public String getAdresse() {
        return adresse;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public String getVille() {
        return ville;
    }

    public void setVille(String ville) {
        this.ville = ville;
    }

    @Override
    public String toString() {
        return nomCampus;
    }
}