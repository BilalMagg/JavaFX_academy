package org.local.fx.academy.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import org.local.fx.academy.dao.DossierDAO;
import org.local.fx.academy.dao.EleveDAO;
import org.local.fx.academy.model.DossierAdministratif;
import org.local.fx.academy.model.Eleve;

import java.time.LocalDate;

public class DossierController {

    @FXML private TextField txtNumInscription;
    @FXML private DatePicker dpDateCreation;
    @FXML private ComboBox<Eleve> cbEleve; // Select student

    @FXML private TableView<DossierAdministratif> tableDossiers;
    @FXML private TableColumn<DossierAdministratif, String> colNum;
    @FXML private TableColumn<DossierAdministratif, String> colDate;

    @FXML private Button btnAjouter;

    private final DossierDAO dossierDao = new DossierDAO();
    private final EleveDAO eleveDao = new EleveDAO();
    private final ObservableList<DossierAdministratif> dossierList = FXCollections.observableArrayList();
    private final ObservableList<Eleve> eleveList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        colNum.setCellValueFactory(new PropertyValueFactory<>("numeroInscription"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("dateCreation"));

        loadDossiers();
        loadEleves();
    }

    private void loadDossiers() {
        dossierList.setAll(dossierDao.findAll());
        tableDossiers.setItems(dossierList);
    }

    private void loadEleves() {
        // In a real app, you might only show students who DON'T have a dossier yet
        eleveList.setAll(eleveDao.findAll());
        cbEleve.setItems(eleveList);
    }

    @FXML
    private void handleAjouter() {
        if (isInputValid()) {
            // Check if this student already has a dossier
            if (dossierDao.findByEleveId(cbEleve.getValue().getId()).isPresent()) {
                showAlert("Erreur", "Cet élève possède déjà un dossier !");
                return;
            }

            DossierAdministratif d = new DossierAdministratif(
                    txtNumInscription.getText(),
                    dpDateCreation.getValue(),
                    cbEleve.getValue().getId()
            );
            dossierDao.save(d);
            loadDossiers();
            txtNumInscription.clear();
        }
    }

    private boolean isInputValid() {
        if (txtNumInscription.getText().isEmpty() || dpDateCreation.getValue() == null || cbEleve.getValue() == null) {
            showAlert("Erreur", "Tous les champs sont obligatoires.");
            return false;
        }
        return true;
    }

    private void showAlert(String title, String msg) {
        new Alert(Alert.AlertType.ERROR, msg).showAndWait();
    }
}