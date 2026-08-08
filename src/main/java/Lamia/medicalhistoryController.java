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

public class medicalhistoryController {
    @javafx.fxml.FXML
    private TableColumn<MedicalRecord ,String>patientIDTC;
    @javafx.fxml.FXML
    private TableColumn<MedicalRecord ,String> dignosisTC;
    @javafx.fxml.FXML
    private TableColumn <MedicalRecord ,String> prescribedTC;
    @javafx.fxml.FXML
    private TableView <MedicalRecord> medicalhistoryTV;
    @javafx.fxml.FXML
    private TableColumn <MedicalRecord ,String>tretamentTC;
    @javafx.fxml.FXML
    private TableColumn dateTC;

    @javafx.fxml.FXML
    public void initialize() {
        patientIDTC.setCellValueFactory(new PropertyValueFactory<MedicalRecord , String>("patientId"));
        dignosisTC.setCellValueFactory(new PropertyValueFactory<MedicalRecord , String>("diagnosis"));
        tretamentTC.setCellValueFactory(new PropertyValueFactory<MedicalRecord, String>("treatment"));
        prescribedTC.setCellValueFactory(new PropertyValueFactory<MedicalRecord ,String>("prescribedMed"));

    }

    @javafx.fxml.FXML
    public void backbutttonOA(ActionEvent actionEvent) {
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
    public void medicalinfofrombinbuttonoA(ActionEvent actionEvent) {
        try {
            File f = new File("Medicalinfo.Bin");
            FileInputStream fis = new FileInputStream(f);
            ObjectInputStream ois = new ObjectInputStream(fis);
            while (true){
                medicalhistoryTV.getItems().add((MedicalRecord)ois.readObject());
            }
        }
        catch (Exception e) {
//

        }

    }
    }
