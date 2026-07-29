package com.rcms.rcms.reportanddataanalysisofficer;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class ResourceAnalysisController {

    @FXML private TextField periodField;
    @FXML private TextArea outputArea;

    @FXML
    public void analyzeResources(ActionEvent event) {
        String period = periodField.getText().trim();

        if (period.isEmpty()) {
            showAlert("Validation Error", "Please enter an analysis period.");
            return;
        }

        outputArea.setText(
                "Resource Analysis\n\n" +
                        "Period: " + period + "\n" +
                        "Food Usage: 82%\n" +
                        "Medicine Usage: 64%\n" +
                        "Supply Usage: 71%\n" +
                        "Stock Status: Sufficient\n" +
                        "Trend: Slight increase in food consumption\n"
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