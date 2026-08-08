package com.example.refugeecampmanagement;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("FirstPageView.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("VasanChor Refugee Camp Management Application");
        stage.setScene(scene);
        stage.show();
    }
}
