package com.rcms.rcms.securityofficer;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class IncidentRecordsController {

    @FXML private TextField searchField;
    @FXML private TableView<?> tableView;

    @FXML
    public void searchRecords(ActionEvent event) {
        String query = searchField.getText().trim();
        if (query.isEmpty()) {
            showAlert("Validation Error", "Enter an Incident ID or date range.");
            return;
        }
        showAlert("Search", "Search feature is ready. Connect it to your data file or database next.");
    }

    @FXML
    public void backToDashboard(ActionEvent event) {
        Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
        ViewLoader.load(stage,
                "/com/rcms/rcms/securityofficer/SecurityOfficerDashboard.fxml",
                "RCMS - Security Officer Dashboard");
    }

    private void showAlert(String title, String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}