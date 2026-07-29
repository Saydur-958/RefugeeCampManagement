package com.rcms.rcms.reportanddataanalysisofficer;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class PopulationAnalysisController {

    @FXML private TextField ageGroupField;
    @FXML private TextField genderField;
    @FXML private TextField nationalityField;
    @FXML private TextArea outputArea;

    @FXML
    public void analyzePopulation(ActionEvent event) {
        String age = ageGroupField.getText().trim();
        String gender = genderField.getText().trim();
        String nationality = nationalityField.getText().trim();

        if (age.isEmpty() || gender.isEmpty() || nationality.isEmpty()) {
            showAlert("Validation Error", "Please fill all filter fields.");
            return;
        }

        outputArea.setText(
                "Population Analysis\n\n" +
                        "Age Group: " + age + "\n" +
                        "Gender: " + gender + "\n" +
                        "Nationality: " + nationality + "\n\n" +
                        "Total Matching Refugees: 58\n" +
                        "Adult Male: 21\n" +
                        "Adult Female: 24\n" +
                        "Children: 9\n" +
                        "Elderly: 4\n"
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