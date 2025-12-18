package com.mybus.modele;

public class Etudiant {
    private int idEtudiant;
    private String nom;
    private String prenom;
    private String email;
    private String telephone;
    private String numeroMatricule;
    private int idCampus;
    private String nomCampus; // Pour affichage

    // Constructeur par défaut
    public Etudiant() {
    }

    // Constructeur avec paramètres
    public Etudiant(int idEtudiant, String nom, String prenom, String email, 
                    String telephone, String numeroMatricule, int idCampus) {
        this.idEtudiant = idEtudiant;
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.telephone = telephone;
        this.numeroMatricule = numeroMatricule;
        this.idCampus = idCampus;
    }

    // Constructeur sans ID
    public Etudiant(String nom, String prenom, String email, String telephone, 
                    String numeroMatricule, int idCampus) {
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
        this.telephone = telephone;
        this.numeroMatricule = numeroMatricule;
        this.idCampus = idCampus;
    }

    // Getters et Setters
    public int getIdEtudiant() {
        return idEtudiant;
    }

    public void setIdEtudiant(int idEtudiant) {
        this.idEtudiant = idEtudiant;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelephone() {
        return telephone;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public String getNumeroMatricule() {
        return numeroMatricule;
    }

    public void setNumeroMatricule(String numeroMatricule) {
        this.numeroMatricule = numeroMatricule;
    }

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

    @Override
    public String toString() {
        return nom + " " + prenom + " (" + numeroMatricule + ")";
    }
}