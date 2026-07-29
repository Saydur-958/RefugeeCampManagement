package com.rcms.rcms.reportanddataanalysisofficer;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class EmergencyReportController {

    @FXML private TextField startDateField;
    @FXML private TextField endDateField;
    @FXML private TextArea outputArea;

    @FXML
    public void generateEmergencyReport(ActionEvent event) {
        String start = startDateField.getText().trim();
        String end = endDateField.getText().trim();

        if (start.isEmpty() || end.isEmpty()) {
            showAlert("Validation Error", "Enter both start and end dates.");
            return;
        }

        outputArea.setText(
                "Emergency Report\n\n" +
                        "Date Range: " + start + " to " + end + "\n" +
                        "Emergency Count: 7\n" +
                        "Average Response Time: 6 minutes\n" +
                        "High Severity Events: 2\n" +
                        "Medium Severity Events: 3\n" +
                        "Low Severity Events: 2\n"
        );
    }

    @FXML
    public void backToDashboard(ActionEvent event) {
        Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
        ViewLoader.load(stage,
                "/com/rcms/rcms/reportanddataanalysisofficer/ReportOfficerDashboard.fxml",
                "RCMS - Report Officer Dashboard");
    }

    private void showAlert(String title, String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}