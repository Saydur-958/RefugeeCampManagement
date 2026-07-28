package com.rcms.rcms.securityofficer;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ListView;
import javafx.stage.Stage;

public class EmergencyAlertsController {

    @FXML private ListView<String> alertsList;

    @FXML
    public void initialize() {
        alertsList.getItems().addAll(
                "Alert-001 | Fire near Block C | High",
                "Alert-002 | Medical emergency at Gate 2 | Critical"
        );
    }

    @FXML
    public void refreshAlerts(ActionEvent event) {
        showAlert("Refresh", "Alerts refreshed successfully.");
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