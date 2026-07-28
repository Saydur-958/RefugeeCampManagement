package com.rcms.rcms.securityofficer;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class IncidentFormController {

    @FXML private TextField incidentTypeField;
    @FXML private TextField locationField;
    @FXML private TextField dateField;
    @FXML private TextField timeField;
    @FXML private TextArea descriptionField;

    @FXML
    public void saveIncident(ActionEvent event) {
        String incidentType = incidentTypeField.getText().trim();
        String location = locationField.getText().trim();
        String date = dateField.getText().trim();
        String time = timeField.getText().trim();
        String description = descriptionField.getText().trim();

        if (incidentType.isEmpty() || location.isEmpty() || date.isEmpty() || time.isEmpty() || description.isEmpty()) {
            showAlert("Validation Error", "Please fill in all fields.");
            return;
        }

        showAlert("Success", "Incident saved successfully.");
        incidentTypeField.clear();
        locationField.clear();
        dateField.clear();
        timeField.clear();
        descriptionField.clear();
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