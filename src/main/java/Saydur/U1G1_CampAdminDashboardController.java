package Saydur;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.io.IOException;

public class U1G1_CampAdminDashboardController
{
    @javafx.fxml.FXML
    private AnchorPane U1G1_APfxid;
    @javafx.fxml.FXML
    private BorderPane dashboardBorderPane;
    @javafx.fxml.FXML
    private Label Usernamefxid;

    @javafx.fxml.FXML
    public void initialize() {
    }


    @javafx.fxml.FXML
    public void U1G8OA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void U1G7OA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void U1G6OA(ActionEvent actionEvent) throws IOException{
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/Saydur/U1G6-AssignStaff.fxml"));
        dashboardBorderPane.setCenter(fxmlLoader.load());
    }

    @javafx.fxml.FXML
    public void U1G5OA(ActionEvent actionEvent) throws IOException{
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/Saydur/U1G5-MonitorClinicCapacities.fxml"));
        dashboardBorderPane.setCenter(fxmlLoader.load());
    }

    @javafx.fxml.FXML
    public void U1G4OA(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/Saydur/U1G4-NewShelterAllocations-View.fxml"));
        /*
        Scene scene = new Scene(fxmlLoader.load());
        //Stage stage = new Stage();
        Stage stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();
         */
        dashboardBorderPane.setCenter(fxmlLoader.load());

    }

    @javafx.fxml.FXML
    public void U1G3OA(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/Saydur/U1G3-WaterSupplyStatus-View.fxml"));
        dashboardBorderPane.setCenter(fxmlLoader.load());
    }

    @javafx.fxml.FXML
    public void U1G2OA(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/Saydur/U1G2-FoodAndSupplyInventory-View.fxml"));
        dashboardBorderPane.setCenter(fxmlLoader.load());
    }

    @javafx.fxml.FXML
    public void U1G1OA(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/Saydur/U1G1-CampAdminDashBoard-View.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        //Stage stage = new Stage();
        Stage stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();


    }

    @javafx.fxml.FXML
    public void LogOutOA(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/example/refugeecampmanagement/FirstPageView.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        //Stage stage = new Stage();
        Stage stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();
    }
}