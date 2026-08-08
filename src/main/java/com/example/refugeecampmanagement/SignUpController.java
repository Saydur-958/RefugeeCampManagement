package com.example.refugeecampmanagement;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

import java.io.Serializable;

import static java.lang.Integer.parseInt;

public class SignUpController
{
    @javafx.fxml.FXML
    private TextField SignupFullName;
    @javafx.fxml.FXML
    private TextField SignupAge;
    @javafx.fxml.FXML
    private TextField SignupGender;
    @javafx.fxml.FXML
    private TextField SignupPassword;
    @javafx.fxml.FXML
    private TextField SignupUserID;


    @javafx.fxml.FXML
    private TextField SignupEmail;

    ArrayList<UserSignUp> userList;

    @javafx.fxml.FXML
    public void initialize() {
        userList = new ArrayList<UserSignUp>();
    }

    @javafx.fxml.FXML
    public void SignupOA(ActionEvent actionEvent) throws IOException {
        UserSignUp U = new UserSignUp(
                parseInt(SignupUserID.getText()),
                SignupFullName.getText(),
                SignupPassword.getText(),
                SignupEmail.getText()
        );
        userList.add(U);

        SignupUserID.clear();
        SignupFullName.clear();
        SignupPassword.clear();
        SignupEmail.clear();
        SignupGender.clear();
        SignupAge.clear();

        File f = new File("UserList.bin");
        FileOutputStream fos = null;
        ObjectOutputStream oos = null;
        if (f.exists()) {
            fos = new FileOutputStream(f, true);
            oos = new AppendableObjectOutputStream(fos);
            oos.writeObject(U);

            System.out.println("Existed and input successful ");
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("LoginViewNew.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            //Stage stage = new Stage();
            Stage stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
            stage.setScene(scene);
            stage.show();

        }else {
            fos = new FileOutputStream(f);
            oos = new ObjectOutputStream(fos);

            oos.writeObject(U);

            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("LoginViewNew.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            //Stage stage = new Stage();
            Stage stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
            stage.setScene(scene);
            stage.show();
        }
        oos.close();
    }
}