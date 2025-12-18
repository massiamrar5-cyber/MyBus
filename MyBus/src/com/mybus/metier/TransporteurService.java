package com.mybus.metier;

import com.mybus.dao.TransporteurDAO;
import com.mybus.modele.Transporteur;
import java.util.List;
import javax.swing.JOptionPane;

public class TransporteurService {
    private TransporteurDAO transporteurDAO;
    
    public TransporteurService() {
        this.transporteurDAO = new TransporteurDAO();
    }
    
    // Ajouter un transporteur avec validation
    public boolean ajouterTransporteur(Transporteur transporteur) {
        // Validation
        if (transporteur.getNomTransporteur() == null || transporteur.getNomTransporteur().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Le nom du transporteur est obligatoire !", 
                "Erreur", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        // Ajout
        boolean resultat = transporteurDAO.ajouter(transporteur);
        if (resultat) {
            JOptionPane.showMessageDialog(null, "Transporteur ajouté avec succès !", 
                "Succès", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "Erreur lors de l'ajout du transporteur !", 
                "Erreur", JOptionPane.ERROR_MESSAGE);
        }
        return resultat;
    }
    
    // Modifier un transporteur
    public boolean modifierTransporteur(Transporteur transporteur) {
        if (transporteur.getNomTransporteur() == null || transporteur.getNomTransporteur().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Le nom du transporteur est obligatoire !", 
                "Erreur", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        boolean resultat = transporteurDAO.modifier(transporteur);
        if (resultat) {
            JOptionPane.showMessageDialog(null, "Transporteur modifié avec succès !", 
                "Succès", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "Erreur lors de la modification !", 
                "Erreur", JOptionPane.ERROR_MESSAGE);
        }
        return resultat;
    }
    
    // Supprimer un transporteur
    public boolean supprimerTransporteur(int id) {
        int confirmation = JOptionPane.showConfirmDialog(null, 
            "Êtes-vous sûr de vouloir supprimer ce transporteur ?\n" +
            "Toutes les lignes et bus associés seront également supprimés.", 
            "Confirmation", JOptionPane.YES_NO_OPTION);
        
        if (confirmation == JOptionPane.YES_OPTION) {
            boolean resultat = transporteurDAO.supprimer(id);
            if (resultat) {
                JOptionPane.showMessageDialog(null, "Transporteur supprimé avec succès !", 
                    "Succès", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null, "Erreur lors de la suppression !", 
                    "Erreur", JOptionPane.ERROR_MESSAGE);
            }
            return resultat;
        }
        return false;
    }
    
    // Récupérer tous les transporteurs
    public List<Transporteur> getAllTransporteurs() {
        return transporteurDAO.getAll();
    }
    
    // Récupérer un transporteur par ID
    public Transporteur getTransporteurById(int id) {
        return transporteurDAO.getById(id);
    }
}