package com.rcms.rcms.securityofficer;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class LostAndFoundController {

    @FXML private TextField itemTypeField;
    @FXML private TextField locationField;
    @FXML private TextField dateField;
    @FXML private TextArea descriptionField;

    @FXML
    public void saveRecord(ActionEvent event) {
        if (itemTypeField.getText().trim().isEmpty()
                || locationField.getText().trim().isEmpty()
                || dateField.getText().trim().isEmpty()
                || descriptionField.getText().trim().isEmpty()) {
            showAlert("Validation Error", "Please fill in all fields.");
            return;
        }

        showAlert("Success", "Lost/Found record saved.");
    }

    @FXML
    public void backToDashboard(ActionEvent event) {
        Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
        ViewLoader.load(stage,
                "/com/rcms/rcms/securityofficer/SecurityOfficerDashboard.fxml",
                "RCMS - Security Officer Dashboard");
    }

    private void showAlert(String title, String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}