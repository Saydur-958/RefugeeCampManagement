package com.rcms.rcms.reportanddataanalysisofficer;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class DataComparisonController {

    @FXML private TextField period1Field;
    @FXML private TextField period2Field;
    @FXML private TextArea outputArea;

    @FXML
    public void compareData(ActionEvent event) {
        String p1 = period1Field.getText().trim();
        String p2 = period2Field.getText().trim();

        if (p1.isEmpty() || p2.isEmpty()) {
            showAlert("Validation Error", "Please enter both periods.");
            return;
        }

        outputArea.setText(
                "Data Comparison\n\n" +
                        "Period 1: " + p1 + "\n" +
                        "Period 2: " + p2 + "\n\n" +
                        "Registrations: Increased by 12%\n" +
                        "Food Usage: Increased by 8%\n" +
                        "Medical Visits: Decreased by 5%\n"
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