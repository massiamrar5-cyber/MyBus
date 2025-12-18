package com.mybus.metier;

import com.mybus.dao.LigneDAO;
import com.mybus.modele.Ligne;
import java.util.List;
import javax.swing.JOptionPane;

public class LigneService {
    private LigneDAO ligneDAO;
    
    public LigneService() {
        this.ligneDAO = new LigneDAO();
    }
    
    public boolean ajouterLigne(Ligne ligne) {
        if (ligne.getNomLigne() == null || ligne.getNomLigne().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Le nom de la ligne est obligatoire !", 
                "Erreur", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        if (ligne.getIdTransporteur() <= 0) {
            JOptionPane.showMessageDialog(null, "Veuillez sélectionner un transporteur !", 
                "Erreur", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        boolean resultat = ligneDAO.ajouter(ligne);
        if (resultat) {
            JOptionPane.showMessageDialog(null, "Ligne ajoutée avec succès !", 
                "Succès", JOptionPane.INFORMATION_MESSAGE);
        }
        return resultat;
    }
    
    public boolean modifierLigne(Ligne ligne) {
        if (ligne.getNomLigne() == null || ligne.getNomLigne().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Le nom de la ligne est obligatoire !", 
                "Erreur", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        boolean resultat = ligneDAO.modifier(ligne);
        if (resultat) {
            JOptionPane.showMessageDialog(null, "Ligne modifiée avec succès !", 
                "Succès", JOptionPane.INFORMATION_MESSAGE);
        }
        return resultat;
    }
    
    public boolean supprimerLigne(int id) {
        int confirmation = JOptionPane.showConfirmDialog(null, 
            "Êtes-vous sûr de vouloir supprimer cette ligne ?", 
            "Confirmation", JOptionPane.YES_NO_OPTION);
        
        if (confirmation == JOptionPane.YES_OPTION) {
            boolean resultat = ligneDAO.supprimer(id);
            if (resultat) {
                JOptionPane.showMessageDialog(null, "Ligne supprimée avec succès !", 
                    "Succès", JOptionPane.INFORMATION_MESSAGE);
            }
            return resultat;
        }
        return false;
    }
    
    public List<Ligne> getAllLignes() {
        return ligneDAO.getAll();
    }
    
    public List<Ligne> getLignesByTransporteur(int idTransporteur) {
        return ligneDAO.getByTransporteur(idTransporteur);
    }
}