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

public class RegisterPatientController {
    private Object mainPane;
    @FXML
    private TextField bloodgroupTF;
    @FXML
    private TextField ageTF;
    @FXML
    private TextField genderTF;
    @FXML
    private TextField patientNameTF;
    @FXML
    private TextField patientIDTF;
    ArrayList<Patient> patientlist ;

    @javafx.fxml.FXML
    public void initialize() {
        patientlist = new ArrayList<Patient>();
    }


    @FXML
    public void backbuttonOA(ActionEvent actionEvent)  {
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

    @FXML
    public void registerpatientlistOA(ActionEvent actionEvent) {
        Patient p = new Patient(patientIDTF.getText(), patientNameTF.getText(),
                Integer.parseInt(ageTF.getText()),genderTF.getText(),bloodgroupTF.getText() );

        patientlist.add(p);
//        patientIDTF.clear();
//        patientNameTF.clear();

    }

    @FXML
    public void registerTextfilelistOA(ActionEvent actionEvent) {
        FileWriter fw = null;
        try {
            File f = new File("PatientInfo.txt");


            if(f.exists()){
                fw = new FileWriter(f,true);
            }
            else {
                fw = new FileWriter(f);
            }
            String str = "";
            for (Patient p : patientlist){
                str+=p.toString("abc");
            }

            fw.write(str);
            fw.close();
        }
        catch ( Exception e){
            System.out.println(e.getMessage());
        }
    }

    @FXML
    public void registerbuttonToBinaryOA(ActionEvent actionEvent) {
        try {
            File f = new File("PatientInfo.Bin");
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
            for (Patient p : patientlist){
                oos.writeObject(p);
            }
            oos.close();

        } catch (Exception e) {

        }


    }


}