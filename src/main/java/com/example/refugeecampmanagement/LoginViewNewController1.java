package com.example.refugeecampmanagement;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.ObjectInputStream;

public class LoginViewNewController1
{
    @javafx.fxml.FXML
    private TextField loginPassword;
    @javafx.fxml.FXML
    private TextField loginUserID;
    // UserSignUp user = null;

    @javafx.fxml.FXML
    public void initialize() {

    }

    @javafx.fxml.FXML
    public void LoginButtonOA(ActionEvent actionEvent) {
        try {
            File file = new File("Userlist.bin");
            if (!file.exists()) {
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Alrt");
                alert.setContentText("No User Created yet");
                return;
            }

            FileInputStream fis = new FileInputStream(file);
            ObjectInputStream ois = new ObjectInputStream(fis);

            while (true) {
                UserSignUp user = (UserSignUp) ois.readObject();

                System.out.println(user);
                System.out.println(user.getUserID());
                System.out.println(loginUserID.getText());
                System.out.println(user.getPassword());
                System.out.println(loginPassword.getText());

                if (user.getUserID() == Integer.parseInt(loginUserID.getText().trim())) {
                    if (user.getPassword().equals(loginPassword.getText().trim())) {
                        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("LogIn-View.fxml"));
                        Scene scene = new Scene(fxmlLoader.load());
                        //Stage stage = new Stage();
                        Stage stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
                        stage.setScene(scene);
                        stage.show();
                        break;

                    }
                }
            }
            ois.close();
        }
        catch (EOFException a) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Alrt");
            alert.setContentText("Username AND Password does not match");
            alert.showAndWait();

        }
        catch (Exception e) {
            System.out.println("Error found " + e);
        }

    }
}