package Lamia;

import com.example.refugeecampmanagement.AppendableObjectOutputStream;
import com.example.refugeecampmanagement.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.File;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

public class scheduleappointmentController
{
    @javafx.fxml.FXML
    private DatePicker appointmentDP;
    @javafx.fxml.FXML
    private TextField patientIDTF;
    @javafx.fxml.FXML
    private TextField appointmenttimeTF;
    ArrayList <Appointment> appointmentarraylist;

    @javafx.fxml.FXML
    public void initialize() {
        appointmentarraylist = new ArrayList<Appointment>();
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

    @javafx.fxml.FXML
    public void addtoarray(ActionEvent actionEvent) {
        Appointment a = new Appointment ( appointmentDP.getValue(), appointmenttimeTF.getText() , patientIDTF.getText());
        appointmentarraylist.add(a);
    }

    @javafx.fxml.FXML
    public void addtobinbuttonOA(ActionEvent actionEvent) {
        try {
            File f = new File("AppointmentInfo.Bin");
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
            for (Appointment a: appointmentarraylist){
                oos.writeObject(a);
            }
            oos.close();

        } catch (Exception e) {

        }


    }
    }
