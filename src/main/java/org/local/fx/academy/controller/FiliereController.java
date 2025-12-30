package org.local.fx.academy.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import org.local.fx.academy.dao.FiliereDAO;
import org.local.fx.academy.dao.CRUD;
import org.local.fx.academy.model.Filiere;

import java.util.Optional;
import java.util.UUID;

public class FiliereController {

    // UI Elements
    @FXML
    private TextField txtCode;
    @FXML
    private TextField txtNom;
    @FXML
    private TextField txtDescription;
    @FXML
    private TableView<Filiere> tableFilieres;
    @FXML
    private TableColumn<Filiere, String> colCode;
    @FXML
    private TableColumn<Filiere, String> colNom;
    @FXML
    private TableColumn<Filiere, String> colDescription;
    @FXML
    private Button btnAjouter;
    @FXML
    private Button btnModifier;
    @FXML
    private Button btnSupprimer;

    // Data & DAO
    private final CRUD<Filiere, UUID> filiereDao = new FiliereDAO();
    private final ObservableList<Filiere> filiereList = FXCollections.observableArrayList();
    private Filiere selectedFiliere;

    @FXML
    public void initialize() {
        // Configure Table Columns
        colCode.setCellValueFactory(new PropertyValueFactory<>("code"));
        colNom.setCellValueFactory(new PropertyValueFactory<>("nom"));
        colDescription.setCellValueFactory(new PropertyValueFactory<>("description"));

        // Load Data
        loadFilieres();

        // Listen for Table Selection
        tableFilieres.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                selectedFiliere = newSelection;
                txtCode.setText(newSelection.getCode());
                txtNom.setText(newSelection.getNom());
                txtDescription.setText(newSelection.getDescription());
                setButtonsState(true);
            } else {
                clearForm();
            }
        });

        setButtonsState(false);
    }

    private void loadFilieres() {
        filiereList.setAll(filiereDao.findAll());
        tableFilieres.setItems(filiereList);
    }

    @FXML
    private void handleAjouter() {
        if (isInputValid()) {
            Filiere filiere = new Filiere(txtCode.getText(), txtNom.getText(), txtDescription.getText());
            filiereDao.save(filiere);
            loadFilieres();
            clearForm();
        }
    }

    @FXML
    private void handleModifier() {
        if (selectedFiliere != null && isInputValid()) {
            selectedFiliere.setCode(txtCode.getText());
            selectedFiliere.setNom(txtNom.getText());
            selectedFiliere.setDescription(txtDescription.getText());
            filiereDao.update(selectedFiliere);
            loadFilieres();
            clearForm();
        }
    }

    @FXML
    private void handleSupprimer() {
        if (selectedFiliere != null) {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Confirmation");
            alert.setHeaderText("Supprimer la filière ?");
            alert.setContentText("Attention: Cela pourrait échouer si des étudiants y sont inscrits.");

            Optional<ButtonType> result = alert.showAndWait();
            if (result.isPresent() && result.get() == ButtonType.OK) {
                filiereDao.delete(selectedFiliere.getId());
                loadFilieres();
                clearForm();
            }
        }
    }

    @FXML
    private void handleVider() {
        clearForm();
    }

    private void clearForm() {
        txtCode.clear();
        txtNom.clear();
        txtDescription.clear();
        selectedFiliere = null;
        tableFilieres.getSelectionModel().clearSelection();
        setButtonsState(false);
    }

    private void setButtonsState(boolean isSelected) {
        btnAjouter.setDisable(isSelected);
        btnModifier.setDisable(!isSelected);
        btnSupprimer.setDisable(!isSelected);
    }

    private boolean isInputValid() {
        String errorMessage = "";
        if (txtCode.getText() == null || txtCode.getText().length() == 0)
            errorMessage += "Code invalide!\n";
        if (txtNom.getText() == null || txtNom.getText().length() == 0)
            errorMessage += "Nom invalide!\n";

        if (errorMessage.length() == 0)
            return true;
        else {
            showAlert("Erreur de validation", errorMessage);
            return false;
        }
    }

    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setContentText(content);
        alert.showAndWait();
    }
}