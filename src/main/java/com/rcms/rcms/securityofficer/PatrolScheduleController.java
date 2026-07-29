package com.rcms.rcms.securityofficer;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class PatrolScheduleController {

    @FXML private TextField areaField;
    @FXML private TextField dateField;
    @FXML private TextField timeField;
    @FXML private TextField officerField;

    @FXML
    public void saveSchedule(ActionEvent event) {
        if (areaField.getText().trim().isEmpty()
                || dateField.getText().trim().isEmpty()
                || timeField.getText().trim().isEmpty()
                || officerField.getText().trim().isEmpty()) {
            showAlert("Validation Error", "Please fill in all fields.");
            return;
        }

        showAlert("Success", "Patrol schedule saved.");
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