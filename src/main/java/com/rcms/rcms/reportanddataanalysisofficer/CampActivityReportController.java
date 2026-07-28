package com.rcms.rcms.reportanddataanalysisofficer;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class CampActivityReportController {

    @FXML private TextField startDateField;
    @FXML private TextField endDateField;
    @FXML private TextArea outputArea;

    @FXML
    public void generateReport(ActionEvent event) {
        String start = startDateField.getText().trim();
        String end = endDateField.getText().trim();

        if (start.isEmpty() || end.isEmpty()) {
            showAlert("Validation Error", "Please enter start date and end date.");
            return;
        }

        outputArea.setText(
                "Camp Activity Report\n\n" +
                        "Date Range: " + start + " to " + end + "\n" +
                        "Registration Summary: 120\n" +
                        "Shelter Allocations: 95\n" +
                        "Medical Visits: 42\n" +
                        "Food Distribution Events: 88\n" +
                        "Supply Distribution Events: 33\n"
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