package org.local.fx.academy.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import org.local.fx.academy.dao.CoursDAO;
import org.local.fx.academy.dao.CRUD;
import org.local.fx.academy.model.Cours;

import java.util.Optional;
import java.util.UUID;

public class CoursController {

    @FXML
    private TextField txtCode;
    @FXML
    private TextField txtIntitule;
    @FXML
    private TextArea txtDescription;
    @FXML
    private TableView<Cours> tableCours;
    @FXML
    private TableColumn<Cours, String> colCode;
    @FXML
    private TableColumn<Cours, String> colIntitule;
    @FXML
    private TableColumn<Cours, String> colDescription;
    @FXML
    private Button btnAjouter, btnModifier, btnSupprimer;

    private final CRUD<Cours, UUID> coursDao = new CoursDAO();
    private final ObservableList<Cours> coursList = FXCollections.observableArrayList();
    private Cours selectedCours;

    @FXML
    public void initialize() {
        colCode.setCellValueFactory(new PropertyValueFactory<>("code"));
        colIntitule.setCellValueFactory(new PropertyValueFactory<>("intitule"));
        colDescription.setCellValueFactory(new PropertyValueFactory<>("description"));

        loadCours();

        tableCours.getSelectionModel().selectedItemProperty().addListener((obs, old, newSelection) -> {
            if (newSelection != null) {
                selectedCours = newSelection;
                txtCode.setText(newSelection.getCode());
                txtIntitule.setText(newSelection.getIntitule());
                txtDescription.setText(newSelection.getDescription());
                setButtonsState(true);
            } else {
                clearForm();
            }
        });
        setButtonsState(false);
    }

    private void loadCours() {
        coursList.setAll(coursDao.findAll());
        tableCours.setItems(coursList);
    }

    @FXML
    private void handleAjouter() {
        if (isInputValid()) {
            Cours c = new Cours(txtCode.getText(), txtIntitule.getText(), txtDescription.getText());
            coursDao.save(c);
            loadCours();
            clearForm();
        }
    }

    @FXML
    private void handleModifier() {
        if (selectedCours != null && isInputValid()) {
            selectedCours.setCode(txtCode.getText());
            selectedCours.setIntitule(txtIntitule.getText());
            selectedCours.setDescription(txtDescription.getText());
            coursDao.update(selectedCours);
            loadCours();
            clearForm();
        }
    }

    @FXML
    private void handleSupprimer() {
        if (selectedCours != null) {
            if (confirmDelete()) {
                coursDao.delete(selectedCours.getId());
                loadCours();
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
        txtIntitule.clear();
        txtDescription.clear();
        selectedCours = null;
        tableCours.getSelectionModel().clearSelection();
        setButtonsState(false);
    }

    private void setButtonsState(boolean isSelected) {
        btnAjouter.setDisable(isSelected);
        btnModifier.setDisable(!isSelected);
        btnSupprimer.setDisable(!isSelected);
    }

    private boolean isInputValid() {
        if (txtCode.getText().isEmpty() || txtIntitule.getText().isEmpty()) {
            showAlert("Erreur", "Le code et l'intitulé sont obligatoires.");
            return false;
        }
        return true;
    }

    private boolean confirmDelete() {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Supprimer ce cours ?", ButtonType.YES, ButtonType.NO);
        return alert.showAndWait().orElse(ButtonType.NO) == ButtonType.YES;
    }

    private void showAlert(String title, String msg) {
        new Alert(Alert.AlertType.ERROR, msg).showAndWait();
    }
}