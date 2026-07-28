package com.rcms.rcms.reportanddataanalysisofficer;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class CampPerformanceController {

    @FXML private TextField medicalField;
    @FXML private TextField shelterField;
    @FXML private TextField foodField;
    @FXML private TextArea outputArea;

    @FXML
    public void generatePerformanceReport(ActionEvent event) {
        if (medicalField.getText().trim().isEmpty()
                || shelterField.getText().trim().isEmpty()
                || foodField.getText().trim().isEmpty()) {
            showAlert("Validation Error", "Please fill all KPI fields.");
            return;
        }

        outputArea.setText(
                "Camp Performance Analysis\n\n" +
                        "Medical KPI: " + medicalField.getText().trim() + "%\n" +
                        "Shelter KPI: " + shelterField.getText().trim() + "%\n" +
                        "Food KPI: " + foodField.getText().trim() + "%\n\n" +
                        "Overall Performance: Good\n" +
                        "Average KPI: 90%\n"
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