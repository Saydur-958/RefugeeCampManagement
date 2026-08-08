package Lamia;
import com.example.refugeecampmanagement.AppendableObjectOutputStream;
import com.example.refugeecampmanagement.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
//mport org.w3c.dom.Node;
//import org.w3c.dom.Node;
import javax.imageio.stream.FileImageOutputStream;
import java.io.*;
import java.util.ArrayList;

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

public class recorddiagnosisandtrtController
{
    @javafx.fxml.FXML
    private TextField treatmentTF;
    @javafx.fxml.FXML
    private TextField diagnosisTF;
    @javafx.fxml.FXML
    private TextField patientIDTF;
    @javafx.fxml.FXML
    private TextField prescribedMedTF;
    ArrayList <MedicalRecord> medicalRecordlist;



    @javafx.fxml.FXML
    public void initialize() {
        medicalRecordlist = new ArrayList<MedicalRecord>();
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
    public void savetothearraybuttonOA(ActionEvent actionEvent) {
        MedicalRecord m = new MedicalRecord(diagnosisTF.getText(),patientIDTF.getText(), treatmentTF.getText(),prescribedMedTF.getText());
        medicalRecordlist.add(m);
    }

    @javafx.fxml.FXML
    public void savetothebinbuttonOA(ActionEvent actionEvent) {
        try {
            File f = new File("Medicalinfo.Bin");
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
            for (MedicalRecord m: medicalRecordlist){
                oos.writeObject(m);
            }
            oos.close();

        } catch (Exception e) {

        }


    }
}