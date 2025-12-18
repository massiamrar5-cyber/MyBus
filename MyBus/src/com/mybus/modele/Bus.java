package com.mybus.modele;

public class Bus {
    private int idBus;
    private String numeroBus;
    private int capacite;
    private String etat; // Disponible, En maintenance, Hors service
    private int idTransporteur;
    private String nomTransporteur; // Pour affichage

    // Constructeur par défaut
    public Bus() {
    }

    // Constructeur avec paramètres
    public Bus(int idBus, String numeroBus, int capacite, String etat, int idTransporteur) {
        this.idBus = idBus;
        this.numeroBus = numeroBus;
        this.capacite = capacite;
        this.etat = etat;
        this.idTransporteur = idTransporteur;
    }

    // Constructeur sans ID
    public Bus(String numeroBus, int capacite, String etat, int idTransporteur) {
        this.numeroBus = numeroBus;
        this.capacite = capacite;
        this.etat = etat;
        this.idTransporteur = idTransporteur;
    }

    // Getters et Setters
    public int getIdBus() {
        return idBus;
    }

    public void setIdBus(int idBus) {
        this.idBus = idBus;
    }

    public String getNumeroBus() {
        return numeroBus;
    }

    public void setNumeroBus(String numeroBus) {
        this.numeroBus = numeroBus;
    }

    public int getCapacite() {
        return capacite;
    }

    public void setCapacite(int capacite) {
        this.capacite = capacite;
    }

    public String getEtat() {
        return etat;
    }

    public void setEtat(String etat) {
        this.etat = etat;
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
        return numeroBus;
    }
}