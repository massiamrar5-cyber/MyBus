package com.mybus.dao;

import com.mybus.modele.Etudiant;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EtudiantDAO {
    
    public boolean ajouter(Etudiant etudiant) {
        String sql = "INSERT INTO ETUDIANT (nom, prenom, email, telephone, numeroMatricule, idCampus) " +
                     "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, etudiant.getNom());
            pstmt.setString(2, etudiant.getPrenom());
            pstmt.setString(3, etudiant.getEmail());
            pstmt.setString(4, etudiant.getTelephone());
            pstmt.setString(5, etudiant.getNumeroMatricule());
            pstmt.setInt(6, etudiant.getIdCampus());
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Erreur : " + e.getMessage());
            return false;
        }
    }
    
    public boolean modifier(Etudiant etudiant) {
        String sql = "UPDATE ETUDIANT SET nom=?, prenom=?, email=?, telephone=?, " +
                     "numeroMatricule=?, idCampus=? WHERE idEtudiant=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, etudiant.getNom());
            pstmt.setString(2, etudiant.getPrenom());
            pstmt.setString(3, etudiant.getEmail());
            pstmt.setString(4, etudiant.getTelephone());
            pstmt.setString(5, etudiant.getNumeroMatricule());
            pstmt.setInt(6, etudiant.getIdCampus());
            pstmt.setInt(7, etudiant.getIdEtudiant());
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Erreur : " + e.getMessage());
            return false;
        }
    }
    
    public boolean supprimer(int id) {
        String sql = "DELETE FROM ETUDIANT WHERE idEtudiant=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Erreur : " + e.getMessage());
            return false;
        }
    }
    
    public List<Etudiant> getAll() {
        List<Etudiant> liste = new ArrayList<>();
        String sql = "SELECT e.*, c.nomCampus FROM ETUDIANT e " +
                     "JOIN CAMPUS c ON e.idCampus = c.idCampus " +
                     "ORDER BY e.nom, e.prenom";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Etudiant e = new Etudiant(
                    rs.getInt("idEtudiant"),
                    rs.getString("nom"),
                    rs.getString("prenom"),
                    rs.getString("email"),
                    rs.getString("telephone"),
                    rs.getString("numeroMatricule"),
                    rs.getInt("idCampus")
                );
                e.setNomCampus(rs.getString("nomCampus"));
                liste.add(e);
            }
            
        } catch (SQLException e) {
            System.err.println("Erreur : " + e.getMessage());
        }
        return liste;
    }
    
    public Etudiant getByMatricule(String matricule) {
        String sql = "SELECT e.*, c.nomCampus FROM ETUDIANT e " +
                     "JOIN CAMPUS c ON e.idCampus = c.idCampus " +
                     "WHERE e.numeroMatricule=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, matricule);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                Etudiant e = new Etudiant(
                    rs.getInt("idEtudiant"),
                    rs.getString("nom"),
                    rs.getString("prenom"),
                    rs.getString("email"),
                    rs.getString("telephone"),
                    rs.getString("numeroMatricule"),
                    rs.getInt("idCampus")
                );
                e.setNomCampus(rs.getString("nomCampus"));
                return e;
            }
            
        } catch (SQLException e) {
            System.err.println("Erreur : " + e.getMessage());
        }
        return null;
    }
}