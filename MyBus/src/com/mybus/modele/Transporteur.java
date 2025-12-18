package com.mybus.modele;

public class Transporteur {
    private int idTransporteur;
    private String nomTransporteur;
    private String telephone;
    private String email;

    // Constructeur par défaut
    public Transporteur() {
    }

    // Constructeur avec paramètres
    public Transporteur(int idTransporteur, String nomTransporteur, String telephone, String email) {
        this.idTransporteur = idTransporteur;
        this.nomTransporteur = nomTransporteur;
        this.telephone = telephone;
        this.email = email;
    }

    // Constructeur sans ID (pour insertion)
    public Transporteur(String nomTransporteur, String telephone, String email) {
        this.nomTransporteur = nomTransporteur;
        this.telephone = telephone;
        this.email = email;
    }

    // Getters et Setters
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

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return nomTransporteur;
    }
}