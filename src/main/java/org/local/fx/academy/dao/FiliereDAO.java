package org.local.fx.academy.dao;

import org.local.fx.academy.model.Filiere;
import org.local.fx.academy.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class FiliereDAO implements CRUD<Filiere, UUID> {

    private Connection connection = DBConnection.getConnection();

    @Override
    public void save(Filiere filiere) {
        String sql = "INSERT INTO filiere (id, code, nom, description) VALUES (?, ?, ?, ?)";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            // Generate UUID if not present (though our DB defaults handle it,
            // Java needs to know the ID if we want to use the object immediately)
            if (filiere.getId() == null) {
                filiere.setId(UUID.randomUUID());
            }

            ps.setObject(1, filiere.getId());
            ps.setString(2, filiere.getCode());
            ps.setString(3, filiere.getNom());
            ps.setString(4, filiere.getDescription());

            ps.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Error saving Filiere: " + e.getMessage());
            // In a real app, you might re-throw this as a custom RuntimeException
        }
    }

    @Override
    public Optional<Filiere> findById(UUID id) {
        String sql = "SELECT * FROM filiere WHERE id = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setObject(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Filiere filiere = new Filiere(
                            (UUID) rs.getObject("id"),
                            rs.getString("code"),
                            rs.getString("nom"),
                            rs.getString("description"));
                    return Optional.of(filiere);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error finding Filiere: " + e.getMessage());
        }
        return Optional.empty();
    }

    @Override
    public List<Filiere> findAll() {
        List<Filiere> filieres = new ArrayList<>();
        String sql = "SELECT * FROM filiere";

        try (Statement st = connection.createStatement();
                ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Filiere filiere = new Filiere(
                        (UUID) rs.getObject("id"),
                        rs.getString("code"),
                        rs.getString("nom"),
                        rs.getString("description"));
                filieres.add(filiere);
            }
        } catch (SQLException e) {
            System.err.println("Error listing Filieres: " + e.getMessage());
        }
        return filieres;
    }

    @Override
    public void update(Filiere filiere) {
        String sql = "UPDATE filiere SET code = ?, nom = ?, description = ? WHERE id = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, filiere.getCode());
            ps.setString(2, filiere.getNom());
            ps.setString(3, filiere.getDescription());
            ps.setObject(4, filiere.getId());

            ps.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Error updating Filiere: " + e.getMessage());
        }
    }

    @Override
    public void delete(UUID id) {
        // Warning: This might fail if the Filiere has students (Foreign Key constraint)
        // We will handle that rule in the Controller or Service layer later.
        String sql = "DELETE FROM filiere WHERE id = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setObject(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Error deleting Filiere: " + e.getMessage());
        }
    }

    // Specific method for Many-to-Many relation
    public void associateCours(UUID filiereId, UUID coursId) {
        String sql = "INSERT INTO filiere_cours (filiere_id, cours_id) VALUES (?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setObject(1, filiereId);
            ps.setObject(2, coursId);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error associating Cours to Filiere: " + e.getMessage());
        }
    }
}