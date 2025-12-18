package com.mybus.metier;

import com.mybus.dao.HoraireDAO;
import com.mybus.modele.Horaire;
import java.util.List;
import javax.swing.JOptionPane;

public class HoraireService {
    private HoraireDAO horaireDAO;
    
    public HoraireService() {
        this.horaireDAO = new HoraireDAO();
    }
    
    public boolean ajouterHoraire(Horaire horaire) {
        // Validation
        if (horaire.getIdLigne() <= 0) {
            JOptionPane.showMessageDialog(null, "Veuillez sélectionner une ligne !", 
                "Erreur", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        if (horaire.getIdCampus() <= 0) {
            JOptionPane.showMessageDialog(null, "Veuillez sélectionner un campus !", 
                "Erreur", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        if (horaire.getHeureDepart() == null || horaire.getHeureRetour() == null) {
            JOptionPane.showMessageDialog(null, "Les heures de départ et retour sont obligatoires !", 
                "Erreur", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        if (horaire.getNombreBus() <= 0) {
            JOptionPane.showMessageDialog(null, "Le nombre de bus doit être supérieur à 0 !", 
                "Erreur", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        // Vérifier que l'heure de retour est après l'heure de départ
        if (horaire.getHeureRetour().before(horaire.getHeureDepart())) {
            JOptionPane.showMessageDialog(null, "L'heure de retour doit être après l'heure de départ !", 
                "Erreur", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        boolean resultat = horaireDAO.ajouter(horaire);
        if (resultat) {
            JOptionPane.showMessageDialog(null, "Horaire ajouté avec succès !", 
                "Succès", JOptionPane.INFORMATION_MESSAGE);
        }
        return resultat;
    }
    
    public boolean modifierHoraire(Horaire horaire) {
        if (horaire.getHeureDepart() == null || horaire.getHeureRetour() == null) {
            JOptionPane.showMessageDialog(null, "Les heures sont obligatoires !", 
                "Erreur", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        if (horaire.getHeureRetour().before(horaire.getHeureDepart())) {
            JOptionPane.showMessageDialog(null, "L'heure de retour doit être après l'heure de départ !", 
                "Erreur", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        boolean resultat = horaireDAO.modifier(horaire);
        if (resultat) {
            JOptionPane.showMessageDialog(null, "Horaire modifié avec succès !", 
                "Succès", JOptionPane.INFORMATION_MESSAGE);
        }
        return resultat;
    }
    
    public boolean supprimerHoraire(int id) {
        int confirmation = JOptionPane.showConfirmDialog(null, 
            "Êtes-vous sûr de vouloir supprimer cet horaire ?", 
            "Confirmation", JOptionPane.YES_NO_OPTION);
        
        if (confirmation == JOptionPane.YES_OPTION) {
            boolean resultat = horaireDAO.supprimer(id);
            if (resultat) {
                JOptionPane.showMessageDialog(null, "Horaire supprimé avec succès !", 
                    "Succès", JOptionPane.INFORMATION_MESSAGE);
            }
            return resultat;
        }
        return false;
    }
    
    public List<Horaire> getAllHoraires() {
        return horaireDAO.getAll();
    }
    
    public List<Horaire> getHorairesByCampus(int idCampus) {
        return horaireDAO.getHorairesByCampus(idCampus);
    }
}