package org.local.fx.academy.dao;

import org.local.fx.academy.model.DossierAdministratif;
import org.local.fx.academy.util.DBConnection;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class DossierDAO implements CRUD<DossierAdministratif,UUID> {

    private final Connection connection = DBConnection.getConnection();

    @Override
    public void save(DossierAdministratif dossier) {
        String sql = "INSERT INTO dossier_administratif (id, numero_inscription, date_creation, eleve_id) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            if (dossier.getId() == null) {
                dossier.setId(UUID.randomUUID());
            }
            ps.setObject(1, dossier.getId());
            ps.setString(2, dossier.getNumeroInscription());
            ps.setDate(3, java.sql.Date.valueOf(dossier.getDateCreation()));
            ps.setObject(4, dossier.getEleveId()); // Unique Foreign Key
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error saving Dossier: " + e.getMessage());
        }
    }

    @Override
    public Optional<DossierAdministratif> findById(UUID id) {
        String sql = "SELECT * FROM dossier_administratif WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setObject(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapResultSetToDossier(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error finding Dossier: " + e.getMessage());
        }
        return Optional.empty();
    }

    // Additional helper: Find by Eleve ID (Since it's 1-to-1)
    public Optional<DossierAdministratif> findByEleveId(UUID eleveId) {
        String sql = "SELECT * FROM dossier_administratif WHERE eleve_id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setObject(1, eleveId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapResultSetToDossier(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Error finding Dossier by Eleve ID: " + e.getMessage());
        }
        return Optional.empty();
    }

    @Override
    public List<DossierAdministratif> findAll() {
        List<DossierAdministratif> dossiers = new ArrayList<>();
        String sql = "SELECT * FROM dossier_administratif";
        try (Statement st = connection.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                dossiers.add(mapResultSetToDossier(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error listing Dossiers: " + e.getMessage());
        }
        return dossiers;
    }

    @Override
    public void update(DossierAdministratif dossier) {
        String sql = "UPDATE dossier_administratif SET numero_inscription = ?, date_creation = ? WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, dossier.getNumeroInscription());
            ps.setDate(2, java.sql.Date.valueOf(dossier.getDateCreation()));
            ps.setObject(3, dossier.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error updating Dossier: " + e.getMessage());
        }
    }

    @Override
    public void delete(UUID id) {
        String sql = "DELETE FROM dossier_administratif WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setObject(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error deleting Dossier: " + e.getMessage());
        }
    }

    private DossierAdministratif mapResultSetToDossier(ResultSet rs) throws SQLException {
        LocalDate date = rs.getDate("date_creation") != null ? rs.getDate("date_creation").toLocalDate() : null;
        return new DossierAdministratif(
                (UUID) rs.getObject("id"),
                rs.getString("numero_inscription"),
                date,
                (UUID) rs.getObject("eleve_id")
        );
    }
}