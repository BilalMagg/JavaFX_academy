package org.local.fx.academy.dao;

import org.local.fx.academy.model.Cours;
import org.local.fx.academy.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class CoursDAO implements CRUD<Cours, UUID> {

    private final Connection connection = DBConnection.getConnection();

    @Override
    public void save(Cours cours) {
        String sql = "INSERT INTO cours (id, code, intitule, description) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            if (cours.getId() == null) {
                cours.setId(UUID.randomUUID());
            }
            ps.setObject(1, cours.getId());
            ps.setString(2, cours.getCode());
            ps.setString(3, cours.getIntitule());
            ps.setString(4, cours.getDescription());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error saving Cours: " + e.getMessage());
        }
    }

    @Override
    public Optional<Cours> findById(UUID id) {
        String sql = "SELECT * FROM cours WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setObject(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapResultSetToCours(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error finding Cours by ID: " + e.getMessage());
        }
        return Optional.empty();
    }

    @Override
    public List<Cours> findAll() {
        List<Cours> courses = new ArrayList<>();
        String sql = "SELECT * FROM cours";
        try (Statement st = connection.createStatement();
                ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                courses.add(mapResultSetToCours(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error listing Cours: " + e.getMessage());
        }
        return courses;
    }

    @Override
    public void update(Cours cours) {
        String sql = "UPDATE cours SET code = ?, intitule = ?, description = ? WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, cours.getCode());
            ps.setString(2, cours.getIntitule());
            ps.setString(3, cours.getDescription());
            ps.setObject(4, cours.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error updating Cours: " + e.getMessage());
        }
    }

    @Override
    public void delete(UUID id) {
        String sql = "DELETE FROM cours WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setObject(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error deleting Cours: " + e.getMessage());
        }
    }

    // Helper: Find all courses associated with a specific Filiere
    public List<Cours> findByFiliere(UUID filiereId) {
        List<Cours> courses = new ArrayList<>();
        String sql = "SELECT c.* FROM cours c " +
                "JOIN filiere_cours fc ON c.id = fc.cours_id " +
                "WHERE fc.filiere_id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setObject(1, filiereId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    courses.add(mapResultSetToCours(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error finding Cours for Filiere: " + e.getMessage());
        }
        return courses;
    }

    private Cours mapResultSetToCours(ResultSet rs) throws SQLException {
        return new Cours(
                (UUID) rs.getObject("id"),
                rs.getString("code"),
                rs.getString("intitule"),
                rs.getString("description"));
    }
}