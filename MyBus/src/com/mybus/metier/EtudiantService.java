package com.mybus.metier;

import com.mybus.dao.EtudiantDAO;
import com.mybus.modele.Etudiant;
import java.util.List;
import java.util.regex.Pattern;
import javax.swing.JOptionPane;

public class EtudiantService {
    private EtudiantDAO etudiantDAO;
    
    public EtudiantService() {
        this.etudiantDAO = new EtudiantDAO();
    }
    
    public boolean ajouterEtudiant(Etudiant etudiant) {
        // Validation
        if (etudiant.getNom() == null || etudiant.getNom().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Le nom est obligatoire !", 
                "Erreur", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        if (etudiant.getPrenom() == null || etudiant.getPrenom().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Le prénom est obligatoire !", 
                "Erreur", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        if (etudiant.getNumeroMatricule() == null || etudiant.getNumeroMatricule().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Le numéro de matricule est obligatoire !", 
                "Erreur", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        // Validation email
        if (etudiant.getEmail() != null && !etudiant.getEmail().isEmpty()) {
            String emailRegex = "^[A-Za-z0-9+_.-]+@(.+)$";
            if (!Pattern.matches(emailRegex, etudiant.getEmail())) {
                JOptionPane.showMessageDialog(null, "Format d'email invalide !", 
                    "Erreur", JOptionPane.ERROR_MESSAGE);
                return false;
            }
        }
        
        if (etudiant.getIdCampus() <= 0) {
            JOptionPane.showMessageDialog(null, "Veuillez sélectionner un campus !", 
                "Erreur", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        boolean resultat = etudiantDAO.ajouter(etudiant);
        if (resultat) {
            JOptionPane.showMessageDialog(null, "Étudiant ajouté avec succès !", 
                "Succès", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "Erreur lors de l'ajout (le matricule existe peut-être déjà) !", 
                "Erreur", JOptionPane.ERROR_MESSAGE);
        }
        return resultat;
    }
    
    public boolean modifierEtudiant(Etudiant etudiant) {
        if (etudiant.getNom() == null || etudiant.getNom().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Le nom est obligatoire !", 
                "Erreur", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        boolean resultat = etudiantDAO.modifier(etudiant);
        if (resultat) {
            JOptionPane.showMessageDialog(null, "Étudiant modifié avec succès !", 
                "Succès", JOptionPane.INFORMATION_MESSAGE);
        }
        return resultat;
    }
    
    public boolean supprimerEtudiant(int id) {
        int confirmation = JOptionPane.showConfirmDialog(null, 
            "Êtes-vous sûr de vouloir supprimer cet étudiant ?", 
            "Confirmation", JOptionPane.YES_NO_OPTION);
        
        if (confirmation == JOptionPane.YES_OPTION) {
            boolean resultat = etudiantDAO.supprimer(id);
            if (resultat) {
                JOptionPane.showMessageDialog(null, "Étudiant supprimé avec succès !", 
                    "Succès", JOptionPane.INFORMATION_MESSAGE);
            }
            return resultat;
        }
        return false;
    }
    
    public List<Etudiant> getAllEtudiants() {
        return etudiantDAO.getAll();
    }
    
    public Etudiant getEtudiantByMatricule(String matricule) {
        return etudiantDAO.getByMatricule(matricule);
    }
}