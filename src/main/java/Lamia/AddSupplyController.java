package Lamia;

import com.example.refugeecampmanagement.AppendableObjectOutputStream;
import com.example.refugeecampmanagement.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.File;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

public class AddSupplyController
{
    @javafx.fxml.FXML
    private TextField categoryTF;
    @javafx.fxml.FXML
    private TextField currentqunatityTF;
    @javafx.fxml.FXML
    private TextField supplynameTF;
    ArrayList<Inventory> inventoryArrayList;

    @javafx.fxml.FXML
    public void initialize() {
        inventoryArrayList = new ArrayList<Inventory>();
    }

    @javafx.fxml.FXML
    public void backbuttonOA(ActionEvent actionEvent) {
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
    public void addbuttonOA(ActionEvent actionEvent) {
        Inventory i = new Inventory(categoryTF.getText(),Integer.parseInt(currentqunatityTF.getText()), supplynameTF.getText());
        inventoryArrayList.add(i);
    }

    @javafx.fxml.FXML
    public void addtobinarybuttonOA(ActionEvent actionEvent) {
        try {
            File f = new File("InventoryStatusinfo.Bin");
            FileOutputStream fos = null;
            ObjectOutputStream oos = null;
            if(f.exists()) {
                fos = new FileOutputStream(f,true);
                oos = new AppendableObjectOutputStream(fos);
            }
            else {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }
            for (Inventory i : inventoryArrayList){
                oos.writeObject(i);
            }
            oos.close();

        } catch (Exception e) {

        }


    }
    }
