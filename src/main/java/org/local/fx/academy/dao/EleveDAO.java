package org.local.fx.academy.dao;

import org.local.fx.academy.model.Eleve;
import org.local.fx.academy.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class EleveDAO implements CRUD<Eleve,UUID> {

    private final Connection connection = DBConnection.getConnection();

    @Override
    public void save(Eleve eleve) {
        String sql = "INSERT INTO eleve (id, matricule, nom, prenom, email, filiere_id) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            if (eleve.getId() == null) {
                eleve.setId(UUID.randomUUID());
            }
            ps.setObject(1, eleve.getId());
            ps.setString(2, eleve.getMatricule());
            ps.setString(3, eleve.getNom());
            ps.setString(4, eleve.getPrenom());
            ps.setString(5, eleve.getEmail());
            ps.setObject(6, eleve.getFiliereId()); // Foreign Key
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error saving Eleve: " + e.getMessage());
        }
    }

    @Override
    public Optional<Eleve> findById(UUID id) {
        String sql = "SELECT * FROM eleve WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setObject(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapResultSetToEleve(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error finding Eleve by ID: " + e.getMessage());
        }
        return Optional.empty();
    }

    @Override
    public List<Eleve> findAll() {
        List<Eleve> eleves = new ArrayList<>();
        String sql = "SELECT * FROM eleve";
        try (Statement st = connection.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                eleves.add(mapResultSetToEleve(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error listing Eleves: " + e.getMessage());
        }
        return eleves;
    }

    @Override
    public void update(Eleve eleve) {
        String sql = "UPDATE eleve SET matricule = ?, nom = ?, prenom = ?, email = ?, filiere_id = ? WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, eleve.getMatricule());
            ps.setString(2, eleve.getNom());
            ps.setString(3, eleve.getPrenom());
            ps.setString(4, eleve.getEmail());
            ps.setObject(5, eleve.getFiliereId());
            ps.setObject(6, eleve.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error updating Eleve: " + e.getMessage());
        }
    }

    @Override
    public void delete(UUID id) {
        String sql = "DELETE FROM eleve WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setObject(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error deleting Eleve: " + e.getMessage());
        }
    }

    // Method to enroll a student in a course (Table eleve_cours)
    public void inscrireCours(UUID eleveId, UUID coursId) {
        String sql = "INSERT INTO eleve_cours (eleve_id, cours_id) VALUES (?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setObject(1, eleveId);
            ps.setObject(2, coursId);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error enrolling Eleve in Cours: " + e.getMessage());
        }
    }

    private Eleve mapResultSetToEleve(ResultSet rs) throws SQLException {
        return new Eleve(
                (UUID) rs.getObject("id"),
                rs.getString("matricule"),
                rs.getString("nom"),
                rs.getString("prenom"),
                rs.getString("email"),
                (UUID) rs.getObject("filiere_id")
        );
    }
}