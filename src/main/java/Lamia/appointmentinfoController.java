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

import java.time.LocalDate;

public class appointmentinfoController {
    @javafx.fxml.FXML
    private TableColumn<Appointment, String> patientIDTC;
    @javafx.fxml.FXML
    private TableColumn<Appointment, String> appTimeTC;
    @javafx.fxml.FXML
    private TableColumn<Appointment, LocalDate> appdateTC;
    @javafx.fxml.FXML
    private TableView<Appointment> appoinmentTV;

    @javafx.fxml.FXML
    public void initialize() {
        patientIDTC.setCellValueFactory(new PropertyValueFactory<Appointment, String>("patientID"));
        appdateTC.setCellValueFactory(new PropertyValueFactory<Appointment, LocalDate>("appointmentDate"));
        appTimeTC.setCellValueFactory(new PropertyValueFactory<Appointment, String>("appointmentTime"));

    }

    @javafx.fxml.FXML
    public void tableviewfrombinbuttonoA(ActionEvent actionEvent) {
        try {
            File f = new File("AppointmentInfo.Bin");
            FileInputStream fis = new FileInputStream(f);
            ObjectInputStream ois = new ObjectInputStream(fis);
            while (true) {
                appoinmentTV.getItems().add((Appointment) ois.readObject());
            }
        } catch (Exception e) {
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
    }}
