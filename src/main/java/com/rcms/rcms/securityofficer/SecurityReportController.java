package com.rcms.rcms.securityofficer;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class SecurityReportController {

    @FXML private TextField startDateField;
    @FXML private TextField endDateField;
    @FXML private TextArea reportArea;

    @FXML
    public void generateReport(ActionEvent event) {
        String start = startDateField.getText().trim();
        String end = endDateField.getText().trim();

        if (start.isEmpty() || end.isEmpty()) {
            showAlert("Validation Error", "Enter start date and end date.");
            return;
        }

        reportArea.setText(
                "Security Report\n\n" +
                        "Date Range: " + start + " to " + end + "\n" +
                        "Total Incidents: 12\n" +
                        "Resolved: 8\n" +
                        "Pending: 4\n" +
                        "Patrols Completed: 20\n" +
                        "Emergency Alerts: 3"
        );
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