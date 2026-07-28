package com.rcms.rcms.reportanddataanalysisofficer;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ListView;
import javafx.stage.Stage;

public class ReportHistoryController {

    @FXML private ListView<String> historyList;

    @FXML
    public void initialize() {
        historyList.getItems().addAll(
                "Camp Activity Report - 2026-01-01 to 2026-01-31",
                "Population Analysis - Female Adults",
                "Resource Analysis - Q1 2026",
                "Emergency Report - 2026-02-10 to 2026-02-20"
        );
    }

    @FXML
    public void refreshHistory(ActionEvent event) {
        showAlert("Refresh", "Report history refreshed.");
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