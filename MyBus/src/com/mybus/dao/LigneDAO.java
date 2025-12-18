package com.mybus.dao;

import com.mybus.modele.Ligne;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LigneDAO {
    
    public boolean ajouter(Ligne ligne) {
        String sql = "INSERT INTO LIGNE (nomLigne, description, idTransporteur) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, ligne.getNomLigne());
            pstmt.setString(2, ligne.getDescription());
            pstmt.setInt(3, ligne.getIdTransporteur());
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Erreur : " + e.getMessage());
            return false;
        }
    }
    
    public boolean modifier(Ligne ligne) {
        String sql = "UPDATE LIGNE SET nomLigne=?, description=?, idTransporteur=? WHERE idLigne=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, ligne.getNomLigne());
            pstmt.setString(2, ligne.getDescription());
            pstmt.setInt(3, ligne.getIdTransporteur());
            pstmt.setInt(4, ligne.getIdLigne());
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Erreur : " + e.getMessage());
            return false;
        }
    }
    
    public boolean supprimer(int id) {
        String sql = "DELETE FROM LIGNE WHERE idLigne=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Erreur : " + e.getMessage());
            return false;
        }
    }
    
    public List<Ligne> getAll() {
        List<Ligne> liste = new ArrayList<>();
        String sql = "SELECT l.*, t.nomTransporteur FROM LIGNE l " +
                     "JOIN TRANSPORTEUR t ON l.idTransporteur = t.idTransporteur " +
                     "ORDER BY l.nomLigne";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Ligne l = new Ligne(
                    rs.getInt("idLigne"),
                    rs.getString("nomLigne"),
                    rs.getString("description"),
                    rs.getInt("idTransporteur")
                );
                l.setNomTransporteur(rs.getString("nomTransporteur"));
                liste.add(l);
            }
            
        } catch (SQLException e) {
            System.err.println("Erreur : " + e.getMessage());
        }
        return liste;
    }
    
    public List<Ligne> getByTransporteur(int idTransporteur) {
        List<Ligne> liste = new ArrayList<>();
        String sql = "SELECT * FROM LIGNE WHERE idTransporteur=? ORDER BY nomLigne";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, idTransporteur);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Ligne l = new Ligne(
                    rs.getInt("idLigne"),
                    rs.getString("nomLigne"),
                    rs.getString("description"),
                    rs.getInt("idTransporteur")
                );
                liste.add(l);
            }
            
        } catch (SQLException e) {
            System.err.println("Erreur : " + e.getMessage());
        }
        return liste;
    }
}