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
import java.io.IOException;
import java.io.ObjectInputStream;


public class ViewPatientController
{
    @javafx.fxml.FXML
    private TableColumn <Patient ,String >patientIDTC;
    @javafx.fxml.FXML
    private TableView<Patient> patientinfoTV;
    @javafx.fxml.FXML
    private TableColumn <Patient, String>genderTC;
    @javafx.fxml.FXML
    private TableColumn <Patient, String> bloodgroupTC;
    @javafx.fxml.FXML
    private TableColumn <Patient , Integer>ageTC;
    @javafx.fxml.FXML
    private TableColumn <Patient , String>patientnameTC;

    @javafx.fxml.FXML
    public void initialize() {
        patientIDTC.setCellValueFactory(new PropertyValueFactory<Patient , String>("patientId"));
        patientnameTC.setCellValueFactory(new PropertyValueFactory<Patient , String>("name"));
        ageTC.setCellValueFactory(new PropertyValueFactory<Patient , Integer>("age"));
        genderTC.setCellValueFactory(new PropertyValueFactory<Patient , String>("gender"));
        bloodgroupTC.setCellValueFactory(new PropertyValueFactory<Patient , String>("bloodGroup"));
    }



    @javafx.fxml.FXML
    public void loadPAtientfromBinaryfileButtonOA(ActionEvent actionEvent) {
        try {
            File f = new File("PatientInfo.Bin");
            FileInputStream fis = new FileInputStream(f);
            ObjectInputStream ois = new ObjectInputStream(fis);
            while (true){
                patientinfoTV.getItems().add((Patient)ois.readObject());
            }
        }
        catch (Exception e) {
//

        }

        }

    @javafx.fxml.FXML
    public void backbuttonOA(ActionEvent actionEvent) {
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
}
