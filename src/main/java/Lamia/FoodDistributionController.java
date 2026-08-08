package Lamia;

import com.example.refugeecampmanagement.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class FoodDistributionController
{
    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void proceedButtonOA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void BackButtonOA(ActionEvent actionEvent) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("/Lamia/reliefsupplydashboardView.fxml"));
            Scene scene = new Scene(fxmlLoader.load());
            //Stage stage = new Stage();
            Stage stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
            stage.setScene(scene);
            stage.show();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}