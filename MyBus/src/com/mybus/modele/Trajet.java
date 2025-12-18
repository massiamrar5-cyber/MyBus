package com.mybus.modele;

import java.sql.Date;
import java.sql.Time;

public class Trajet {
    private int idTrajet;
    private int idLigne;
    private int idBus;
    private Date dateTrajet;
    private Time heureDepart;
    private Time heureArrivee;
    private String statut; // Planifié, En cours, Terminé, Annulé
    
    // Pour affichage
    private String nomLigne;
    private String numeroBus;
    private String nomTransporteur;

    // Constructeur par défaut
    public Trajet() {
    }

    // Constructeur avec paramètres
    public Trajet(int idTrajet, int idLigne, int idBus, Date dateTrajet, 
                  Time heureDepart, Time heureArrivee, String statut) {
        this.idTrajet = idTrajet;
        this.idLigne = idLigne;
        this.idBus = idBus;
        this.dateTrajet = dateTrajet;
        this.heureDepart = heureDepart;
        this.heureArrivee = heureArrivee;
        this.statut = statut;
    }

    // Constructeur sans ID
    public Trajet(int idLigne, int idBus, Date dateTrajet, Time heureDepart, 
                  Time heureArrivee, String statut) {
        this.idLigne = idLigne;
        this.idBus = idBus;
        this.dateTrajet = dateTrajet;
        this.heureDepart = heureDepart;
        this.heureArrivee = heureArrivee;
        this.statut = statut;
    }

    // Getters et Setters
    public int getIdTrajet() {
        return idTrajet;
    }

    public void setIdTrajet(int idTrajet) {
        this.idTrajet = idTrajet;
    }

    public int getIdLigne() {
        return idLigne;
    }

    public void setIdLigne(int idLigne) {
        this.idLigne = idLigne;
    }

    public int getIdBus() {
        return idBus;
    }

    public void setIdBus(int idBus) {
        this.idBus = idBus;
    }

    public Date getDateTrajet() {
        return dateTrajet;
    }

    public void setDateTrajet(Date dateTrajet) {
        this.dateTrajet = dateTrajet;
    }

    public Time getHeureDepart() {
        return heureDepart;
    }

    public void setHeureDepart(Time heureDepart) {
        this.heureDepart = heureDepart;
    }

    public Time getHeureArrivee() {
        return heureArrivee;
    }

    public void setHeureArrivee(Time heureArrivee) {
        this.heureArrivee = heureArrivee;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public String getNomLigne() {
        return nomLigne;
    }

    public void setNomLigne(String nomLigne) {
        this.nomLigne = nomLigne;
    }

    public String getNumeroBus() {
        return numeroBus;
    }

    public void setNumeroBus(String numeroBus) {
        this.numeroBus = numeroBus;
    }

    public String getNomTransporteur() {
        return nomTransporteur;
    }

    public void setNomTransporteur(String nomTransporteur) {
        this.nomTransporteur = nomTransporteur;
    }

    @Override
    public String toString() {
        return nomLigne + " - " + numeroBus + " (" + dateTrajet + ")";
    }
}