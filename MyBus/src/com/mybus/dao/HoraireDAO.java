package com.mybus.dao;

import com.mybus.modele.Horaire;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class HoraireDAO {
    
    public boolean ajouter(Horaire horaire) {
        String sql = "INSERT INTO HORAIRE (idLigne, idCampus, heureDepart, heureRetour, nombreBus, dateDebut, dateFin) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, horaire.getIdLigne());
            pstmt.setInt(2, horaire.getIdCampus());
            pstmt.setTime(3, horaire.getHeureDepart());
            pstmt.setTime(4, horaire.getHeureRetour());
            pstmt.setInt(5, horaire.getNombreBus());
            pstmt.setDate(6, horaire.getDateDebut());
            pstmt.setDate(7, horaire.getDateFin());
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Erreur : " + e.getMessage());
            return false;
        }
    }
    
    public boolean modifier(Horaire horaire) {
        String sql = "UPDATE HORAIRE SET idLigne=?, idCampus=?, heureDepart=?, heureRetour=?, " +
                     "nombreBus=?, dateDebut=?, dateFin=? WHERE idHoraire=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, horaire.getIdLigne());
            pstmt.setInt(2, horaire.getIdCampus());
            pstmt.setTime(3, horaire.getHeureDepart());
            pstmt.setTime(4, horaire.getHeureRetour());
            pstmt.setInt(5, horaire.getNombreBus());
            pstmt.setDate(6, horaire.getDateDebut());
            pstmt.setDate(7, horaire.getDateFin());
            pstmt.setInt(8, horaire.getIdHoraire());
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Erreur : " + e.getMessage());
            return false;
        }
    }
    
    public boolean supprimer(int id) {
        String sql = "DELETE FROM HORAIRE WHERE idHoraire=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Erreur : " + e.getMessage());
            return false;
        }
    }
    
    public List<Horaire> getAll() {
        List<Horaire> liste = new ArrayList<>();
        String sql = "SELECT h.*, l.nomLigne, c.nomCampus, t.nomTransporteur " +
                     "FROM HORAIRE h " +
                     "JOIN LIGNE l ON h.idLigne = l.idLigne " +
                     "JOIN CAMPUS c ON h.idCampus = c.idCampus " +
                     "JOIN TRANSPORTEUR t ON l.idTransporteur = t.idTransporteur " +
                     "ORDER BY c.nomCampus, h.heureDepart";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Horaire h = new Horaire(
                    rs.getInt("idHoraire"),
                    rs.getInt("idLigne"),
                    rs.getInt("idCampus"),
                    rs.getTime("heureDepart"),
                    rs.getTime("heureRetour"),
                    rs.getInt("nombreBus"),
                    rs.getDate("dateDebut"),
                    rs.getDate("dateFin")
                );
                h.setNomLigne(rs.getString("nomLigne"));
                h.setNomCampus(rs.getString("nomCampus"));
                h.setNomTransporteur(rs.getString("nomTransporteur"));
                liste.add(h);
            }
            
        } catch (SQLException e) {
            System.err.println("Erreur : " + e.getMessage());
        }
        return liste;
    }
    
    public List<Horaire> getHorairesByCampus(int idCampus) {
        List<Horaire> liste = new ArrayList<>();
        String sql = "SELECT h.*, l.nomLigne, t.nomTransporteur " +
                     "FROM HORAIRE h " +
                     "JOIN LIGNE l ON h.idLigne = l.idLigne " +
                     "JOIN TRANSPORTEUR t ON l.idTransporteur = t.idTransporteur " +
                     "WHERE h.idCampus=? ORDER BY h.heureDepart";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, idCampus);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Horaire h = new Horaire(
                    rs.getInt("idHoraire"),
                    rs.getInt("idLigne"),
                    rs.getInt("idCampus"),
                    rs.getTime("heureDepart"),
                    rs.getTime("heureRetour"),
                    rs.getInt("nombreBus"),
                    rs.getDate("dateDebut"),
                    rs.getDate("dateFin")
                );
                h.setNomLigne(rs.getString("nomLigne"));
                h.setNomTransporteur(rs.getString("nomTransporteur"));
                liste.add(h);
            }
            
        } catch (SQLException e) {
            System.err.println("Erreur : " + e.getMessage());
        }
        return liste;
    }
}