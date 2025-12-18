package com.mybus.metier;

import com.mybus.dao.TrajetDAO;
import com.mybus.modele.Trajet;
import java.sql.Date;
import java.util.List;
import javax.swing.JOptionPane;

public class TrajetService {
    private TrajetDAO trajetDAO;
    
    public TrajetService() {
        this.trajetDAO = new TrajetDAO();
    }
    
    public boolean ajouterTrajet(Trajet trajet) {
        // Validation
        if (trajet.getIdLigne() <= 0) {
            JOptionPane.showMessageDialog(null, "Veuillez sélectionner une ligne !", 
                "Erreur", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        if (trajet.getIdBus() <= 0) {
            JOptionPane.showMessageDialog(null, "Veuillez sélectionner un bus !", 
                "Erreur", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        if (trajet.getDateTrajet() == null) {
            JOptionPane.showMessageDialog(null, "La date du trajet est obligatoire !", 
                "Erreur", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        if (trajet.getHeureDepart() == null) {
            JOptionPane.showMessageDialog(null, "L'heure de départ est obligatoire !", 
                "Erreur", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        boolean resultat = trajetDAO.ajouter(trajet);
        if (resultat) {
            JOptionPane.showMessageDialog(null, "Trajet ajouté avec succès !", 
                "Succès", JOptionPane.INFORMATION_MESSAGE);
        }
        return resultat;
    }
    
    public boolean modifierTrajet(Trajet trajet) {
        boolean resultat = trajetDAO.modifier(trajet);
        if (resultat) {
            JOptionPane.showMessageDialog(null, "Trajet modifié avec succès !", 
                "Succès", JOptionPane.INFORMATION_MESSAGE);
        }
        return resultat;
    }
    
    public boolean supprimerTrajet(int id) {
        int confirmation = JOptionPane.showConfirmDialog(null, 
            "Êtes-vous sûr de vouloir supprimer ce trajet ?", 
            "Confirmation", JOptionPane.YES_NO_OPTION);
        
        if (confirmation == JOptionPane.YES_OPTION) {
            boolean resultat = trajetDAO.supprimer(id);
            if (resultat) {
                JOptionPane.showMessageDialog(null, "Trajet supprimé avec succès !", 
                    "Succès", JOptionPane.INFORMATION_MESSAGE);
            }
            return resultat;
        }
        return false;
    }
    
    public List<Trajet> getAllTrajets() {
        return trajetDAO.getAll();
    }
    
    public List<Trajet> getTrajetsByDate(Date date) {
        return trajetDAO.getTrajetsByDate(date);
    }
    
    public boolean changerStatutTrajet(int idTrajet, String nouveauStatut) {
        boolean resultat = trajetDAO.changerStatut(idTrajet, nouveauStatut);
        if (resultat) {
            JOptionPane.showMessageDialog(null, "Statut du trajet modifié avec succès !", 
                "Succès", JOptionPane.INFORMATION_MESSAGE);
        }
        return resultat;
    }
    
    // Démarrer un trajet
    public boolean demarrerTrajet(int idTrajet) {
        return changerStatutTrajet(idTrajet, "En cours");
    }
    
    // Terminer un trajet
    public boolean terminerTrajet(int idTrajet) {
        return changerStatutTrajet(idTrajet, "Terminé");
    }
    
    // Annuler un trajet
    public boolean annulerTrajet(int idTrajet) {
        return changerStatutTrajet(idTrajet, "Annulé");
    }
}