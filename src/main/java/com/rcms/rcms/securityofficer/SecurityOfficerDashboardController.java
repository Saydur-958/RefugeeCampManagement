package com.rcms.rcms.securityofficer;

import javafx.event.ActionEvent;
import javafx.stage.Stage;

public class SecurityOfficerDashboardController {

    private Stage getStage(ActionEvent event) {
        return (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
    }

    public void openIncidentForm(ActionEvent event) {
        ViewLoader.load(getStage(event),
                "/com/rcms/rcms/securityofficer/IncidentForm.fxml",
                "RCMS - Report Incident");
    }

    public void openIncidentRecords(ActionEvent event) {
        ViewLoader.load(getStage(event),
                "/com/rcms/rcms/securityofficer/IncidentRecords.fxml",
                "RCMS - Incident Records");
    }

    public void openUpdateIncidentStatus(ActionEvent event) {
        ViewLoader.load(getStage(event),
                "/com/rcms/rcms/securityofficer/UpdateIncidentStatus.fxml",
                "RCMS - Update Incident Status");
    }

    public void openPatrolSchedule(ActionEvent event) {
        ViewLoader.load(getStage(event),
                "/com/rcms/rcms/securityofficer/PatrolSchedule.fxml",
                "RCMS - Patrol Management");
    }

    public void openEmergencyAlerts(ActionEvent event) {
        ViewLoader.load(getStage(event),
                "/com/rcms/rcms/securityofficer/EmergencyAlerts.fxml",
                "RCMS - Emergency Alerts");
    }

    public void openVisitorEntry(ActionEvent event) {
        ViewLoader.load(getStage(event),
                "/com/rcms/rcms/securityofficer/VisitorEntry.fxml",
                "RCMS - Visitor Entry");
    }

    public void openLostAndFound(ActionEvent event) {
        ViewLoader.load(getStage(event),
                "/com/rcms/rcms/securityofficer/LostAndFound.fxml",
                "RCMS - Lost and Found");
    }

    public void openSecurityReport(ActionEvent event) {
        ViewLoader.load(getStage(event),
                "/com/rcms/rcms/securityofficer/SecurityReport.fxml",
                "RCMS - Security Report");
    }

    public void logout(ActionEvent event) {
        ViewLoader.load(getStage(event),
                "/com/rcms/rcms/login.fxml",
                "RCMS - Login");
    }
}