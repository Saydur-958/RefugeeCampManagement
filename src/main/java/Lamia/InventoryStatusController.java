package Lamia;

import com.example.refugeecampmanagement.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.TableView;
import javafx.stage.Stage;

public class InventoryStatusController
{
    @javafx.fxml.FXML
    private TableView inventorystatusTV;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void RefreshButtonOA(ActionEvent actionEvent) {
        inventorystatusTV.getItems().clear();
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