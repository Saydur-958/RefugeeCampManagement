package Lamia;

import com.example.refugeecampmanagement.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.File;
import java.io.FileInputStream;
import java.io.ObjectInputStream;

public class InventoryStatusController
{
    @javafx.fxml.FXML
    private TableView <Inventory> inventorystatusTV;
    @javafx.fxml.FXML
    private TableColumn <Inventory ,String>categoryTC;
    @javafx.fxml.FXML
    private TableColumn<Inventory , String> supplynameTC;
    @javafx.fxml.FXML
    private TableColumn<Inventory , Integer> currentQuantityTC;

    @javafx.fxml.FXML
    public void initialize() {



        categoryTC.setCellValueFactory(new PropertyValueFactory<Inventory, String>("category"));
        currentQuantityTC.setCellValueFactory(new PropertyValueFactory<Inventory ,Integer>("quantity"));
        supplynameTC.setCellValueFactory(new PropertyValueFactory<Inventory ,String>("supply"));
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

    @javafx.fxml.FXML
    public void addfrombinbuttonOA(ActionEvent actionEvent) {
        try {
            File f = new File("InventoryStatusinfo.Bin");
            FileInputStream fis = new FileInputStream(f);
            ObjectInputStream ois = new ObjectInputStream(fis);
            while (true){
                inventorystatusTV.getItems().add((Inventory)ois.readObject());
            }
        }
        catch (Exception e) {
//

        }

    }
}

