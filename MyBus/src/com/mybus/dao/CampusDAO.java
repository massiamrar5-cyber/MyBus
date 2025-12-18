package com.mybus.dao;

import com.mybus.modele.Campus;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CampusDAO {
    
    public boolean ajouter(Campus campus) {
        String sql = "INSERT INTO CAMPUS (nomCampus, adresse, ville) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, campus.getNomCampus());
            pstmt.setString(2, campus.getAdresse());
            pstmt.setString(3, campus.getVille());
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Erreur : " + e.getMessage());
            return false;
        }
    }
    
    public boolean modifier(Campus campus) {
        String sql = "UPDATE CAMPUS SET nomCampus=?, adresse=?, ville=? WHERE idCampus=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, campus.getNomCampus());
            pstmt.setString(2, campus.getAdresse());
            pstmt.setString(3, campus.getVille());
            pstmt.setInt(4, campus.getIdCampus());
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Erreur : " + e.getMessage());
            return false;
        }
    }
    
    public boolean supprimer(int id) {
        String sql = "DELETE FROM CAMPUS WHERE idCampus=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Erreur : " + e.getMessage());
            return false;
        }
    }
    
    public List<Campus> getAll() {
        List<Campus> liste = new ArrayList<>();
        String sql = "SELECT * FROM CAMPUS ORDER BY nomCampus";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Campus c = new Campus(
                    rs.getInt("idCampus"),
                    rs.getString("nomCampus"),
                    rs.getString("adresse"),
                    rs.getString("ville")
                );
                liste.add(c);
            }
            
        } catch (SQLException e) {
            System.err.println("Erreur : " + e.getMessage());
        }
        return liste;
    }
    
    public Campus getById(int id) {
        String sql = "SELECT * FROM CAMPUS WHERE idCampus=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return new Campus(
                    rs.getInt("idCampus"),
                    rs.getString("nomCampus"),
                    rs.getString("adresse"),
                    rs.getString("ville")
                );
            }
            
        } catch (SQLException e) {
            System.err.println("Erreur : " + e.getMessage());
        }
        return null;
    }
}