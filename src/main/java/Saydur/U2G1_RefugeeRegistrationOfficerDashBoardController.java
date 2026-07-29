package Saydur;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class U2G1_RefugeeRegistrationOfficerDashBoardController
{
    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void U2G5OA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void U2G4OA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void U2G7OA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void U2G6OA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void U2G1OA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void U2G3OA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void U2G2OA(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/Saydur/U2G2-CaptureAndVerifyBio-View.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        //Stage stage = new Stage();
        Stage stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();
    }

    @javafx.fxml.FXML
    public void U2G8OA(ActionEvent actionEvent) {
    }
}