package com.mybus.dao;

import com.mybus.modele.Transporteur;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TransporteurDAO {
    
    // Ajouter un transporteur
    public boolean ajouter(Transporteur transporteur) {
        String sql = "INSERT INTO TRANSPORTEUR (nomTransporteur, telephone, email) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, transporteur.getNomTransporteur());
            pstmt.setString(2, transporteur.getTelephone());
            pstmt.setString(3, transporteur.getEmail());
            
            int result = pstmt.executeUpdate();
            return result > 0;
            
        } catch (SQLException e) {
            System.err.println("Erreur lors de l'ajout du transporteur : " + e.getMessage());
            return false;
        }
    }
    
    // Modifier un transporteur
    public boolean modifier(Transporteur transporteur) {
        String sql = "UPDATE TRANSPORTEUR SET nomTransporteur=?, telephone=?, email=? WHERE idTransporteur=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, transporteur.getNomTransporteur());
            pstmt.setString(2, transporteur.getTelephone());
            pstmt.setString(3, transporteur.getEmail());
            pstmt.setInt(4, transporteur.getIdTransporteur());
            
            int result = pstmt.executeUpdate();
            return result > 0;
            
        } catch (SQLException e) {
            System.err.println("Erreur lors de la modification : " + e.getMessage());
            return false;
        }
    }
    
    // Supprimer un transporteur
    public boolean supprimer(int id) {
        String sql = "DELETE FROM TRANSPORTEUR WHERE idTransporteur=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            int result = pstmt.executeUpdate();
            return result > 0;
            
        } catch (SQLException e) {
            System.err.println("Erreur lors de la suppression : " + e.getMessage());
            return false;
        }
    }
    
    // Récupérer tous les transporteurs
    public List<Transporteur> getAll() {
        List<Transporteur> liste = new ArrayList<>();
        String sql = "SELECT * FROM TRANSPORTEUR ORDER BY nomTransporteur";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Transporteur t = new Transporteur(
                    rs.getInt("idTransporteur"),
                    rs.getString("nomTransporteur"),
                    rs.getString("telephone"),
                    rs.getString("email")
                );
                liste.add(t);
            }
            
        } catch (SQLException e) {
            System.err.println("Erreur lors de la récupération : " + e.getMessage());
        }
        return liste;
    }
    
    // Récupérer un transporteur par ID
    public Transporteur getById(int id) {
        String sql = "SELECT * FROM TRANSPORTEUR WHERE idTransporteur=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return new Transporteur(
                    rs.getInt("idTransporteur"),
                    rs.getString("nomTransporteur"),
                    rs.getString("telephone"),
                    rs.getString("email")
                );
            }
            
        } catch (SQLException e) {
            System.err.println("Erreur lors de la récupération : " + e.getMessage());
        }
        return null;
    }
}