package com.mybus.modele;

import java.sql.Time;
import java.sql.Date;

public class Horaire {
    private int idHoraire;
    private int idLigne;
    private int idCampus;
    private Time heureDepart;
    private Time heureRetour;
    private int nombreBus;
    private Date dateDebut;
    private Date dateFin;
    
    // Pour affichage
    private String nomLigne;
    private String nomCampus;
    private String nomTransporteur;

    // Constructeur par défaut
    public Horaire() {
    }

    // Constructeur avec paramètres
    public Horaire(int idHoraire, int idLigne, int idCampus, Time heureDepart, 
                   Time heureRetour, int nombreBus, Date dateDebut, Date dateFin) {
        this.idHoraire = idHoraire;
        this.idLigne = idLigne;
        this.idCampus = idCampus;
        this.heureDepart = heureDepart;
        this.heureRetour = heureRetour;
        this.nombreBus = nombreBus;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
    }

    // Constructeur sans ID
    public Horaire(int idLigne, int idCampus, Time heureDepart, Time heureRetour, 
                   int nombreBus, Date dateDebut, Date dateFin) {
        this.idLigne = idLigne;
        this.idCampus = idCampus;
        this.heureDepart = heureDepart;
        this.heureRetour = heureRetour;
        this.nombreBus = nombreBus;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
    }

    // Getters et Setters
    public int getIdHoraire() {
        return idHoraire;
    }

    public void setIdHoraire(int idHoraire) {
        this.idHoraire = idHoraire;
    }

    public int getIdLigne() {
        return idLigne;
    }

    public void setIdLigne(int idLigne) {
        this.idLigne = idLigne;
    }

    public int getIdCampus() {
        return idCampus;
    }

    public void setIdCampus(int idCampus) {
        this.idCampus = idCampus;
    }

    public Time getHeureDepart() {
        return heureDepart;
    }

    public void setHeureDepart(Time heureDepart) {
        this.heureDepart = heureDepart;
    }

    public Time getHeureRetour() {
        return heureRetour;
    }

    public void setHeureRetour(Time heureRetour) {
        this.heureRetour = heureRetour;
    }

    public int getNombreBus() {
        return nombreBus;
    }

    public void setNombreBus(int nombreBus) {
        this.nombreBus = nombreBus;
    }

    public Date getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(Date dateDebut) {
        this.dateDebut = dateDebut;
    }

    public Date getDateFin() {
        return dateFin;
    }

    public void setDateFin(Date dateFin) {
        this.dateFin = dateFin;
    }

    public String getNomLigne() {
        return nomLigne;
    }

    public void setNomLigne(String nomLigne) {
        this.nomLigne = nomLigne;
    }

    public String getNomCampus() {
        return nomCampus;
    }

    public void setNomCampus(String nomCampus) {
        this.nomCampus = nomCampus;
    }

    public String getNomTransporteur() {
        return nomTransporteur;
    }

    public void setNomTransporteur(String nomTransporteur) {
        this.nomTransporteur = nomTransporteur;
    }

    @Override
    public String toString() {
        return nomLigne + " - " + nomCampus + " (" + heureDepart + ")";
    }
}