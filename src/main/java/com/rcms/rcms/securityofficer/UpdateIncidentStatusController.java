package com.rcms.rcms.securityofficer;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class UpdateIncidentStatusController {

    @FXML private TextField incidentIdField;
    @FXML private ChoiceBox<String> statusChoiceBox;

    @FXML
    public void initialize() {
        statusChoiceBox.getItems().addAll("Pending", "Investigating", "Resolved");
        statusChoiceBox.setValue("Pending");
    }

    @FXML
    public void updateStatus(ActionEvent event) {
        String incidentId = incidentIdField.getText().trim();
        String status = statusChoiceBox.getValue();

        if (incidentId.isEmpty()) {
            showAlert("Validation Error", "Enter Incident ID.");
            return;
        }

        showAlert("Success", "Incident status updated to: " + status);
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