package com.rcms.rcms;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class LoginController {

    @FXML private TextField usernameField;
    @FXML private ChoiceBox<String> roleChoiceBox;
    @FXML private PasswordField passwordField;

    @FXML
    public void initialize() {
        roleChoiceBox.getItems().addAll(
                "Security Officer",
                "Report and Data Analysis Officer",
                "Admin",
                "Other"
        );
        roleChoiceBox.setValue("Security Officer");
    }

    @FXML
    private void handleLogin() {
        String username = usernameField.getText().trim();
        String password = passwordField.getText().trim();
        String role = roleChoiceBox.getValue();

        if (username.isEmpty() || password.isEmpty() || role == null || role.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Validation Error", "Please fill in username, role and password.");
            return;
        }

        if (UserStore.login(username, password, role)) {
            Stage stage = (Stage) usernameField.getScene().getWindow();

            if (role.equalsIgnoreCase("Security Officer")) {
                loadScene(stage,
                        "/com/rcms/rcms/securityofficer/SecurityOfficerDashboard.fxml",
                        "RCMS - Security Officer Dashboard");
            } else if (role.equalsIgnoreCase("Report and Data Analysis Officer")) {
                loadScene(stage,
                        "/com/rcms/rcms/reportanddataanalysisofficer/ReportOfficerDashboard.fxml",
                        "RCMS - Report and Data Analysis Officer Dashboard");
            } else {
                showAlert(Alert.AlertType.INFORMATION, "Success", "Login successful!");
            }
        } else {
            showAlert(Alert.AlertType.ERROR, "Login Failed", "Invalid username, password or role.");
        }
    }

    @FXML
    private void goToSignup() {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/com/rcms/rcms/signup.fxml"));
            Stage stage = (Stage) usernameField.getScene().getWindow();
            stage.setScene(new Scene(root, 900, 600));
            stage.setTitle("RCMS - Signup");
        } catch (Exception e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Error", "Could not open signup page.");
        }
    }

    private void loadScene(Stage stage, String fxmlPath, String title) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource(fxmlPath));
            stage.setScene(new Scene(root, 1100, 700));
            stage.setTitle(title);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Error", "Could not open " + title);
        }
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}