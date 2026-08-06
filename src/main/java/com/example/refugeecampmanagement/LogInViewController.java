package com.example.refugeecampmanagement;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

public class LogInViewController
{
    @javafx.fxml.FXML
    private AnchorPane mainpane;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void SecuritOfficerLogInOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void RefugeeRegistrationOfficerLogInOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void ReportAndDataAnalysisOfficerLogInOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void FoodDistributionOfficerLogInOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void CampAdministratorLogInOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void ReliefSupplyOfficerLogInOA(ActionEvent actionEvent) {
        try {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/Lamia/reliefsupplydashboardView.fxml"));
        Scene scene = new Scene (fxmlLoader.load());
        //Stage stage = new Stage();
        Stage stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();

    } catch (Exception e) {
        e.printStackTrace();
    }

    }

    @javafx.fxml.FXML
    public void MedicalOfficerLogInOA(ActionEvent actionEvent) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/Lamia/dashboardview.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            //Stage stage = new Stage();
            Stage stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
            stage.setScene(scene);
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @javafx.fxml.FXML
    public void ShelterManagementOfficerLogInOA(ActionEvent actionEvent) {
    }
}