package com.mybus.dao;

import com.mybus.modele.Trajet;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TrajetDAO {
    
    public boolean ajouter(Trajet trajet) {
        String sql = "INSERT INTO TRAJET (idLigne, idBus, dateTrajet, heureDepart, heureArrivee, statut) " +
                     "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, trajet.getIdLigne());
            pstmt.setInt(2, trajet.getIdBus());
            pstmt.setDate(3, trajet.getDateTrajet());
            pstmt.setTime(4, trajet.getHeureDepart());
            pstmt.setTime(5, trajet.getHeureArrivee());
            pstmt.setString(6, trajet.getStatut());
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Erreur : " + e.getMessage());
            return false;
        }
    }
    
    public boolean modifier(Trajet trajet) {
        String sql = "UPDATE TRAJET SET idLigne=?, idBus=?, dateTrajet=?, heureDepart=?, " +
                     "heureArrivee=?, statut=? WHERE idTrajet=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, trajet.getIdLigne());
            pstmt.setInt(2, trajet.getIdBus());
            pstmt.setDate(3, trajet.getDateTrajet());
            pstmt.setTime(4, trajet.getHeureDepart());
            pstmt.setTime(5, trajet.getHeureArrivee());
            pstmt.setString(6, trajet.getStatut());
            pstmt.setInt(7, trajet.getIdTrajet());
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Erreur : " + e.getMessage());
            return false;
        }
    }
    
    public boolean supprimer(int id) {
        String sql = "DELETE FROM TRAJET WHERE idTrajet=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Erreur : " + e.getMessage());
            return false;
        }
    }
    
    public List<Trajet> getAll() {
        List<Trajet> liste = new ArrayList<>();
        String sql = "SELECT t.*, l.nomLigne, b.numeroBus, tr.nomTransporteur " +
                     "FROM TRAJET t " +
                     "JOIN LIGNE l ON t.idLigne = l.idLigne " +
                     "JOIN BUS b ON t.idBus = b.idBus " +
                     "JOIN TRANSPORTEUR tr ON l.idTransporteur = tr.idTransporteur " +
                     "ORDER BY t.dateTrajet DESC, t.heureDepart";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Trajet t = new Trajet(
                    rs.getInt("idTrajet"),
                    rs.getInt("idLigne"),
                    rs.getInt("idBus"),
                    rs.getDate("dateTrajet"),
                    rs.getTime("heureDepart"),
                    rs.getTime("heureArrivee"),
                    rs.getString("statut")
                );
                t.setNomLigne(rs.getString("nomLigne"));
                t.setNumeroBus(rs.getString("numeroBus"));
                t.setNomTransporteur(rs.getString("nomTransporteur"));
                liste.add(t);
            }
            
        } catch (SQLException e) {
            System.err.println("Erreur : " + e.getMessage());
        }
        return liste;
    }
    
    public List<Trajet> getTrajetsByDate(Date date) {
        List<Trajet> liste = new ArrayList<>();
        String sql = "SELECT t.*, l.nomLigne, b.numeroBus FROM TRAJET t " +
                     "JOIN LIGNE l ON t.idLigne = l.idLigne " +
                     "JOIN BUS b ON t.idBus = b.idBus " +
                     "WHERE t.dateTrajet=? ORDER BY t.heureDepart";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setDate(1, date);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                Trajet t = new Trajet(
                    rs.getInt("idTrajet"),
                    rs.getInt("idLigne"),
                    rs.getInt("idBus"),
                    rs.getDate("dateTrajet"),
                    rs.getTime("heureDepart"),
                    rs.getTime("heureArrivee"),
                    rs.getString("statut")
                );
                t.setNomLigne(rs.getString("nomLigne"));
                t.setNumeroBus(rs.getString("numeroBus"));
                liste.add(t);
            }
            
        } catch (SQLException e) {
            System.err.println("Erreur : " + e.getMessage());
        }
        return liste;
    }
    
    public boolean changerStatut(int idTrajet, String nouveauStatut) {
        String sql = "UPDATE TRAJET SET statut=? WHERE idTrajet=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, nouveauStatut);
            pstmt.setInt(2, idTrajet);
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Erreur : " + e.getMessage());
            return false;
        }
    }
}