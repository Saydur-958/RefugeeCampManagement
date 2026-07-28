package com.rcms.rcms.reportanddataanalysisofficer;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextArea;
import javafx.stage.Stage;

public class ExportReportsController {

    @FXML private ChoiceBox<String> reportChoiceBox;
    @FXML private ChoiceBox<String> formatChoiceBox;
    @FXML private TextArea outputArea;

    @FXML
    public void initialize() {
        reportChoiceBox.getItems().addAll(
                "Camp Activity Report",
                "Population Analysis",
                "Resource Analysis",
                "Emergency Report",
                "Camp Performance Analysis"
        );
        reportChoiceBox.setValue("Camp Activity Report");

        formatChoiceBox.getItems().addAll("PDF", "Excel", "CSV");
        formatChoiceBox.setValue("PDF");
    }

    @FXML
    public void exportReport(ActionEvent event) {
        String report = reportChoiceBox.getValue();
        String format = formatChoiceBox.getValue();

        if (report == null || format == null) {
            showAlert("Validation Error", "Please choose report and format.");
            return;
        }

        outputArea.setText(
                "Export Report\n\n" +
                        "Report: " + report + "\n" +
                        "Format: " + format + "\n" +
                        "Status: Export completed successfully.\n"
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