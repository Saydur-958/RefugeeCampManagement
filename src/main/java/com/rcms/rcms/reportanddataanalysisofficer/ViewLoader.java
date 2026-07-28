package com.rcms.rcms.reportanddataanalysisofficer;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class ViewLoader {

    public static void load(Stage stage, String fxmlPath, String title) {
        try {
            Parent root = FXMLLoader.load(ViewLoader.class.getResource(fxmlPath));
            stage.setScene(new Scene(root, 1100, 700));
            stage.setTitle(title);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Could not load: " + fxmlPath);
        }
    }
}