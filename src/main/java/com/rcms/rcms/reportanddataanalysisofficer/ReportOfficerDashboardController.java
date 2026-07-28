package com.rcms.rcms.reportanddataanalysisofficer;

import javafx.event.ActionEvent;
import javafx.stage.Stage;

public class ReportOfficerDashboardController {

    private Stage getStage(ActionEvent event) {
        return (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
    }

    public void openCampActivityReport(ActionEvent event) {
        ViewLoader.load(getStage(event),
                "/com/rcms/rcms/reportanddataanalysisofficer/CampActivityReport.fxml",
                "RCMS - Camp Activity Report");
    }

    public void openPopulationAnalysis(ActionEvent event) {
        ViewLoader.load(getStage(event),
                "/com/rcms/rcms/reportanddataanalysisofficer/PopulationAnalysis.fxml",
                "RCMS - Population Analysis");
    }

    public void openResourceAnalysis(ActionEvent event) {
        ViewLoader.load(getStage(event),
                "/com/rcms/rcms/reportanddataanalysisofficer/ResourceAnalysis.fxml",
                "RCMS - Resource Analysis");
    }

    public void openEmergencyReport(ActionEvent event) {
        ViewLoader.load(getStage(event),
                "/com/rcms/rcms/reportanddataanalysisofficer/EmergencyReport.fxml",
                "RCMS - Emergency Report");
    }

    public void openCampPerformance(ActionEvent event) {
        ViewLoader.load(getStage(event),
                "/com/rcms/rcms/reportanddataanalysisofficer/CampPerformance.fxml",
                "RCMS - Camp Performance Analysis");
    }

    public void openExportReports(ActionEvent event) {
        ViewLoader.load(getStage(event),
                "/com/rcms/rcms/reportanddataanalysisofficer/ExportReports.fxml",
                "RCMS - Export Reports");
    }

    public void openDataComparison(ActionEvent event) {
        ViewLoader.load(getStage(event),
                "/com/rcms/rcms/reportanddataanalysisofficer/DataComparison.fxml",
                "RCMS - Data Comparison");
    }

    public void openReportHistory(ActionEvent event) {
        ViewLoader.load(getStage(event),
                "/com/rcms/rcms/reportanddataanalysisofficer/ReportHistory.fxml",
                "RCMS - Report History");
    }

    public void logout(ActionEvent event) {
        ViewLoader.load(getStage(event),
                "/com/rcms/rcms/login.fxml",
                "RCMS - Login");
    }
}