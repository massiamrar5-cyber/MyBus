package com.mybus.dao;

import com.mybus.modele.Bus;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BusDAO {
    
    public boolean ajouter(Bus bus) {
        String sql = "INSERT INTO BUS (numeroBus, capacite, etat, idTransporteur) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, bus.getNumeroBus());
            pstmt.setInt(2, bus.getCapacite());
            pstmt.setString(3, bus.getEtat());
            pstmt.setInt(4, bus.getIdTransporteur());
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Erreur : " + e.getMessage());
            return false;
        }
    }
    
    public boolean modifier(Bus bus) {
        String sql = "UPDATE BUS SET numeroBus=?, capacite=?, etat=?, idTransporteur=? WHERE idBus=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, bus.getNumeroBus());
            pstmt.setInt(2, bus.getCapacite());
            pstmt.setString(3, bus.getEtat());
            pstmt.setInt(4, bus.getIdTransporteur());
            pstmt.setInt(5, bus.getIdBus());
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Erreur : " + e.getMessage());
            return false;
        }
    }
    
    public boolean supprimer(int id) {
        String sql = "DELETE FROM BUS WHERE idBus=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            System.err.println("Erreur : " + e.getMessage());
            return false;
        }
    }
    
    public List<Bus> getAll() {
        List<Bus> liste = new ArrayList<>();
        String sql = "SELECT b.*, t.nomTransporteur FROM BUS b " +
                     "JOIN TRANSPORTEUR t ON b.idTransporteur = t.idTransporteur " +
                     "ORDER BY b.numeroBus";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Bus b = new Bus(
                    rs.getInt("idBus"),
                    rs.getString("numeroBus"),
                    rs.getInt("capacite"),
                    rs.getString("etat"),
                    rs.getInt("idTransporteur")
                );
                b.setNomTransporteur(rs.getString("nomTransporteur"));
                liste.add(b);
            }
            
        } catch (SQLException e) {
            System.err.println("Erreur : " + e.getMessage());
        }
        return liste;
    }
    
    public List<Bus> getBusDisponibles() {
        List<Bus> liste = new ArrayList<>();
        String sql = "SELECT * FROM BUS WHERE etat='Disponible' ORDER BY numeroBus";
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Bus b = new Bus(
                    rs.getInt("idBus"),
                    rs.getString("numeroBus"),
                    rs.getInt("capacite"),
                    rs.getString("etat"),
                    rs.getInt("idTransporteur")
                );
                liste.add(b);
            }
            
        } catch (SQLException e) {
            System.err.println("Erreur : " + e.getMessage());
        }
        return liste;
    }
}