package com.mybus.metier;

import com.mybus.dao.BusDAO;
import com.mybus.modele.Bus;
import java.util.List;
import javax.swing.JOptionPane;

public class BusService {
    private BusDAO busDAO;
    
    public BusService() {
        this.busDAO = new BusDAO();
    }
    
    public boolean ajouterBus(Bus bus) {
        if (bus.getNumeroBus() == null || bus.getNumeroBus().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Le numéro du bus est obligatoire !", 
                "Erreur", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        if (bus.getCapacite() <= 0) {
            JOptionPane.showMessageDialog(null, "La capacité doit être supérieure à 0 !", 
                "Erreur", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        if (bus.getIdTransporteur() <= 0) {
            JOptionPane.showMessageDialog(null, "Veuillez sélectionner un transporteur !", 
                "Erreur", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        boolean resultat = busDAO.ajouter(bus);
        if (resultat) {
            JOptionPane.showMessageDialog(null, "Bus ajouté avec succès !", 
                "Succès", JOptionPane.INFORMATION_MESSAGE);
        }
        return resultat;
    }
    
    public boolean modifierBus(Bus bus) {
        if (bus.getNumeroBus() == null || bus.getNumeroBus().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Le numéro du bus est obligatoire !", 
                "Erreur", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        if (bus.getCapacite() <= 0) {
            JOptionPane.showMessageDialog(null, "La capacité doit être supérieure à 0 !", 
                "Erreur", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        
        boolean resultat = busDAO.modifier(bus);
        if (resultat) {
            JOptionPane.showMessageDialog(null, "Bus modifié avec succès !", 
                "Succès", JOptionPane.INFORMATION_MESSAGE);
        }
        return resultat;
    }
    
    public boolean supprimerBus(int id) {
        int confirmation = JOptionPane.showConfirmDialog(null, 
            "Êtes-vous sûr de vouloir supprimer ce bus ?", 
            "Confirmation", JOptionPane.YES_NO_OPTION);
        
        if (confirmation == JOptionPane.YES_OPTION) {
            boolean resultat = busDAO.supprimer(id);
            if (resultat) {
                JOptionPane.showMessageDialog(null, "Bus supprimé avec succès !", 
                    "Succès", JOptionPane.INFORMATION_MESSAGE);
            }
            return resultat;
        }
        return false;
    }
    
    public List<Bus> getAllBus() {
        return busDAO.getAll();
    }
    
    public List<Bus> getBusDisponibles() {
        return busDAO.getBusDisponibles();
    }
    
    // Changer l'état d'un bus
    public boolean changerEtatBus(int idBus, String nouvelEtat) {
        Bus bus = busDAO.getAll().stream()
            .filter(b -> b.getIdBus() == idBus)
            .findFirst()
            .orElse(null);
        
        if (bus != null) {
            bus.setEtat(nouvelEtat);
            return busDAO.modifier(bus);
        }
        return false;
    }
}