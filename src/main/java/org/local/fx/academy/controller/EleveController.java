package org.local.fx.academy.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import org.local.fx.academy.dao.EleveDAO;
import org.local.fx.academy.dao.FiliereDAO;
import org.local.fx.academy.dao.CRUD;
import org.local.fx.academy.model.Eleve;
import org.local.fx.academy.model.Filiere;

import java.util.UUID;

public class EleveController {

    @FXML private TextField txtMatricule;
    @FXML private TextField txtNom;
    @FXML private TextField txtPrenom;
    @FXML private TextField txtEmail;
    @FXML private ComboBox<Filiere> cbFiliere;

    @FXML private TableView<Eleve> tableEleves;
    @FXML private TableColumn<Eleve, String> colMatricule;
    @FXML private TableColumn<Eleve, String> colNom;
    @FXML private TableColumn<Eleve, String> colPrenom;

    @FXML private Button btnAjouter, btnModifier, btnSupprimer;

    private final CRUD<Eleve,UUID> eleveDao = new EleveDAO();
    private final CRUD<Filiere, UUID> filiereDao = new FiliereDAO();

    private final ObservableList<Eleve> eleveList = FXCollections.observableArrayList();
    private final ObservableList<Filiere> filiereList = FXCollections.observableArrayList();

    private Eleve selectedEleve;

    @FXML
    public void initialize() {
        // Setup Columns
        colMatricule.setCellValueFactory(new PropertyValueFactory<>("matricule"));
        colNom.setCellValueFactory(new PropertyValueFactory<>("nom"));
        colPrenom.setCellValueFactory(new PropertyValueFactory<>("prenom"));

        // Load ComboBox Data (Filieres)
        filiereList.setAll(filiereDao.findAll());
        cbFiliere.setItems(filiereList);

        // Load Table Data
        loadEleves();

        // Selection Listener
        tableEleves.getSelectionModel().selectedItemProperty().addListener((obs, old, newVal) -> {
            if (newVal != null) {
                selectedEleve = newVal;
                populateForm(newVal);
                setButtonsState(true);
            } else {
                clearForm();
            }
        });
        setButtonsState(false);
    }

    private void loadEleves() {
        eleveList.setAll(eleveDao.findAll());
        tableEleves.setItems(eleveList);
    }

    private void populateForm(Eleve e) {
        txtMatricule.setText(e.getMatricule());
        txtNom.setText(e.getNom());
        txtPrenom.setText(e.getPrenom());
        txtEmail.setText(e.getEmail());

        // Find and select the correct Filiere object in the ComboBox
        for (Filiere f : filiereList) {
            if (f.getId().equals(e.getFiliereId())) {
                cbFiliere.getSelectionModel().select(f);
                break;
            }
        }
    }

    @FXML
    private void handleAjouter() {
        if (isInputValid()) {
            Eleve e = new Eleve(
                    txtMatricule.getText(),
                    txtNom.getText(),
                    txtPrenom.getText(),
                    txtEmail.getText(),
                    cbFiliere.getValue().getId()
            );
            eleveDao.save(e);
            loadEleves();
            clearForm();
        }
    }

    @FXML
    private void handleModifier() {
        if (selectedEleve != null && isInputValid()) {
            selectedEleve.setMatricule(txtMatricule.getText());
            selectedEleve.setNom(txtNom.getText());
            selectedEleve.setPrenom(txtPrenom.getText());
            selectedEleve.setEmail(txtEmail.getText());
            selectedEleve.setFiliereId(cbFiliere.getValue().getId());

            eleveDao.update(selectedEleve);
            loadEleves();
            clearForm();
        }
    }

    @FXML
    private void handleSupprimer() {
        if (selectedEleve != null) {
            eleveDao.delete(selectedEleve.getId());
            loadEleves();
            clearForm();
        }
    }

    @FXML private void handleVider() { clearForm(); }

    private void clearForm() {
        txtMatricule.clear();
        txtNom.clear();
        txtPrenom.clear();
        txtEmail.clear();
        cbFiliere.getSelectionModel().clearSelection();
        selectedEleve = null;
        tableEleves.getSelectionModel().clearSelection();
        setButtonsState(false);
    }

    private void setButtonsState(boolean isSelected) {
        btnAjouter.setDisable(isSelected);
        btnModifier.setDisable(!isSelected);
        btnSupprimer.setDisable(!isSelected);
    }

    private boolean isInputValid() {
        if (txtMatricule.getText().isEmpty() || cbFiliere.getValue() == null) {
            new Alert(Alert.AlertType.ERROR, "Matricule et Filière obligatoires!").showAndWait();
            return false;
        }
        return true;
    }
}