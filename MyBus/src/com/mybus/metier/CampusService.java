package com.mybus.metier;

import com.mybus.dao.CampusDAO;
import com.mybus.modele.Campus;
import java.util.List;
import javax.swing.JOptionPane;

public class CampusService {
    private CampusDAO campusDAO;
    
    public CampusService() {
        this.campusDAO = new CampusDAO();
    }
    
    public boolean ajouterCampus(Campus campus) {
        if (campus.getNomCampus() == null || campus.getNomCampus().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Le nom du campus est obligatoire !", 
                "Erreur", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        if (campus.getVille() == null || campus.getVille().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "La ville est obligatoire !", 
                "Erreur", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        boolean resultat = campusDAO.ajouter(campus);
        if (resultat) {
            JOptionPane.showMessageDialog(null, "Campus ajouté avec succès !", 
                "Succès", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "Erreur lors de l'ajout !", 
                "Erreur", JOptionPane.ERROR_MESSAGE);
        }
        return resultat;
    }
    
    public boolean modifierCampus(Campus campus) {
        if (campus.getNomCampus() == null || campus.getNomCampus().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Le nom du campus est obligatoire !", 
                "Erreur", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        boolean resultat = campusDAO.modifier(campus);
        if (resultat) {
            JOptionPane.showMessageDialog(null, "Campus modifié avec succès !", 
                "Succès", JOptionPane.INFORMATION_MESSAGE);
        }
        return resultat;
    }
    
    public boolean supprimerCampus(int id) {
        int confirmation = JOptionPane.showConfirmDialog(null, 
            "Êtes-vous sûr de vouloir supprimer ce campus ?", 
            "Confirmation", JOptionPane.YES_NO_OPTION);
        
        if (confirmation == JOptionPane.YES_OPTION) {
            boolean resultat = campusDAO.supprimer(id);
            if (resultat) {
                JOptionPane.showMessageDialog(null, "Campus supprimé avec succès !", 
                    "Succès", JOptionPane.INFORMATION_MESSAGE);
            }
            return resultat;
        }
        return false;
    }
    
    public List<Campus> getAllCampus() {
        return campusDAO.getAll();
    }
    
    public Campus getCampusById(int id) {
        return campusDAO.getById(id);
    }
}