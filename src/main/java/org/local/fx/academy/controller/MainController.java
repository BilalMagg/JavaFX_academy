package org.local.fx.academy.controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;

import java.io.IOException;

public class MainController {

    @FXML
    private BorderPane mainLayout;

    // References to buttons to manage "Active" state style
    @FXML private Button btnFilieres;
    @FXML private Button btnCours;
    @FXML private Button btnEtudiants;
    @FXML private Button btnDossiers;

    @FXML
    private void showFilieres() {
        loadView("FiliereView.fxml");
        updateActiveButton(btnFilieres);
    }

    @FXML
    private void showCours() {
        loadView("CoursView.fxml");
        updateActiveButton(btnCours);
    }

    @FXML
    private void showEtudiants() {
        loadView("EleveView.fxml");
        updateActiveButton(btnEtudiants);
    }

    @FXML
    private void showDossiers() {
        loadView("DossierView.fxml");
        updateActiveButton(btnDossiers);
    }

    private void loadView(String fxmlFileName) {
        try {
            // STRICT PATH: Must match your resources folder structure exactly
            String path = "/org/local/fx/academy/view/" + fxmlFileName;

            FXMLLoader loader = new FXMLLoader(getClass().getResource(path));
            Parent view = loader.load();

            mainLayout.setCenter(view);

        } catch (IOException e) {
            e.printStackTrace(); // Print full error to console
            showAlert("Erreur de Chargement", "Impossible de charger la vue : " + fxmlFileName + "\n\n" + e.getMessage());
        } catch (NullPointerException e) {
            e.printStackTrace();
            showAlert("Fichier Introuvable", "Le fichier FXML est introuvable à l'emplacement :\n/org/local/fx/academy/view/" + fxmlFileName);
        }
    }

    // Helper to highlight the selected menu button
    private void updateActiveButton(Button activeButton) {
        // Reset all buttons to default style
        resetButtonStyle(btnFilieres);
        resetButtonStyle(btnCours);
        resetButtonStyle(btnEtudiants);
        resetButtonStyle(btnDossiers);

        // Highlight the active one
        if (activeButton != null) {
            activeButton.setStyle("-fx-background-color: #34495e; -fx-text-fill: white; -fx-font-weight: bold; -fx-alignment: CENTER_LEFT; -fx-padding: 10 20;");
        }
    }

    private void resetButtonStyle(Button btn) {
        if (btn != null) {
            // Default transparent style for sidebar buttons
            btn.setStyle("-fx-background-color: transparent; -fx-text-fill: white; -fx-alignment: CENTER_LEFT; -fx-padding: 10 20;");
        }
    }

    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}