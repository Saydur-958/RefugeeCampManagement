package faiaz;

import com.example.refugeecampmanagement.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

import java.io.IOException;

public class ShelterManagementOfficerViewController
{
    @javafx.fxml.FXML
    private BorderPane shelterManagementOfficerDashboardBorderPane;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void registerNewFamilyButtonOA(ActionEvent actionEvent) throws IOException{
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/faiaz/RegisterNewFamilyView.fxml"));
//        shelterManagementOfficerDashboardBorderPane.setCenter(fxmlLoader.load());
        Scene scene = new Scene(fxmlLoader.load());
        //Stage stage = new Stage();
        Stage stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        stage.setTitle("Register New Family");
        stage.setScene(scene);
        stage.show();
    }

    @javafx.fxml.FXML
    public void transferShelterButtonOA(ActionEvent actionEvent) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/faiaz/TransferShelterView.fxml"));
            shelterManagementOfficerDashboardBorderPane.setCenter(fxmlLoader.load());
//            Scene scene = new Scene(fxmlLoader.load());
//            Stage stage = new Stage();
//            //Stage stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
//            stage.setTitle("Transfer Shelter");
//            stage.setScene(scene);
//            stage.show();
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void removeFamilyButtonOA(ActionEvent actionEvent) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/faiaz/RemoveFamilyView.fxml"));
//            shelterManagementOfficerDashboardBorderPane.setCenter(fxmlLoader.load());
            Scene scene = new Scene(fxmlLoader.load());
            Stage stage = new Stage();
            //Stage stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
            stage.setTitle("Remove Family From Shelter");
            stage.setScene(scene);
            stage.show();
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void assignShelterButtonOA(ActionEvent actionEvent){
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/faiaz/AssignShelterView.fxml"));
            shelterManagementOfficerDashboardBorderPane.setCenter(fxmlLoader.load());
//            Scene scene = new Scene(fxmlLoader.load());
//            Stage stage = new Stage();
//            //Stage stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
//            stage.setTitle("Assign Shelter");
//            stage.setScene(scene);
//            stage.show();
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }

    @javafx.fxml.FXML
    public void logOutButtonOA(ActionEvent actionEvent)throws IOException{
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("LogIn-View.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        //Stage stage = new Stage();
        Stage stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        stage.setTitle("VasanChor Refugee Camp Management Application");
        stage.setScene(scene);
        stage.show();
    }


    @javafx.fxml.FXML
    public void viewNewFamilyAndAssignedShelterButtonOA(ActionEvent actionEvent) throws IOException{

        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/faiaz/ViewNewFamilyAndAssignedShelterView.fxml"));
        shelterManagementOfficerDashboardBorderPane.setCenter(fxmlLoader.load());
//            Scene scene = new Scene(fxmlLoader.load());
//            Stage stage = new Stage();
//            Stage stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
//            stage.setTitle("View Registered Family");
//            stage.setScene(scene);
//            stage.show();
    }

}