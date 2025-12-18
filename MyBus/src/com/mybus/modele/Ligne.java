package com.mybus.modele;

public class Ligne {
    private int idLigne;
    private String nomLigne;
    private String description;
    private int idTransporteur;
    private String nomTransporteur; // Pour affichage

    // Constructeur par défaut
    public Ligne() {
    }

    // Constructeur avec paramètres
    public Ligne(int idLigne, String nomLigne, String description, int idTransporteur) {
        this.idLigne = idLigne;
        this.nomLigne = nomLigne;
        this.description = description;
        this.idTransporteur = idTransporteur;
    }

    // Constructeur sans ID
    public Ligne(String nomLigne, String description, int idTransporteur) {
        this.nomLigne = nomLigne;
        this.description = description;
        this.idTransporteur = idTransporteur;
    }

    // Getters et Setters
    public int getIdLigne() {
        return idLigne;
    }

    public void setIdLigne(int idLigne) {
        this.idLigne = idLigne;
    }

    public String getNomLigne() {
        return nomLigne;
    }

    public void setNomLigne(String nomLigne) {
        this.nomLigne = nomLigne;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getIdTransporteur() {
        return idTransporteur;
    }

    public void setIdTransporteur(int idTransporteur) {
        this.idTransporteur = idTransporteur;
    }

    public String getNomTransporteur() {
        return nomTransporteur;
    }

    public void setNomTransporteur(String nomTransporteur) {
        this.nomTransporteur = nomTransporteur;
    }

    @Override
    public String toString() {
        return nomLigne;
    }
}