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

public class SignupController {

    @FXML private TextField fullNameField;
    @FXML private TextField emailField;
    @FXML private TextField usernameField;
    @FXML private ChoiceBox<String> roleChoiceBox;
    @FXML private PasswordField passwordField;
    @FXML private PasswordField confirmPasswordField;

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
    private void handleSignup() {
        String fullName = fullNameField.getText().trim();
        String email = emailField.getText().trim();
        String username = usernameField.getText().trim();
        String role = roleChoiceBox.getValue();
        String password = passwordField.getText().trim();
        String confirmPassword = confirmPasswordField.getText().trim();

        if (fullName.isEmpty() || email.isEmpty() || username.isEmpty() || role == null || role.isEmpty()
                || password.isEmpty() || confirmPassword.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Validation Error", "Please fill in all fields.");
            return;
        }

        if (!password.equals(confirmPassword)) {
            showAlert(Alert.AlertType.ERROR, "Password Error", "Passwords do not match.");
            return;
        }

        if (UserStore.exists(username)) {
            showAlert(Alert.AlertType.ERROR, "Signup Failed", "Username already exists.");
            return;
        }

        User user = new User(fullName, email, username, password, role);

        if (UserStore.register(user)) {
            showAlert(Alert.AlertType.INFORMATION, "Success", "Signup successful!");
            goToLogin();
        } else {
            showAlert(Alert.AlertType.ERROR, "Signup Failed", "Could not save user data.");
        }
    }

    @FXML
    private void goToLogin() {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/com/rcms/rcms/login.fxml"));
            Stage stage = (Stage) fullNameField.getScene().getWindow();
            stage.setScene(new Scene(root, 900, 600));
            stage.setTitle("RCMS - Login");
        } catch (Exception e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Error", "Could not open login page.");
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