package com.rcms.rcms.securityofficer;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class VisitorEntryController {

    @FXML private TextField visitorNameField;
    @FXML private TextField visitorIdField;
    @FXML private TextField purposeField;
    @FXML private TextField visitingPersonField;

    @FXML
    public void saveVisitorEntry(ActionEvent event) {
        if (visitorNameField.getText().trim().isEmpty()
                || visitorIdField.getText().trim().isEmpty()
                || purposeField.getText().trim().isEmpty()
                || visitingPersonField.getText().trim().isEmpty()) {
            showAlert("Validation Error", "Please fill in all fields.");
            return;
        }

        showAlert("Success", "Visitor entry saved.");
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