package Lamia;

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
import java.io.IOException;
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

    @javafx.fxml.FXML
    public void initialize() {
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
    public void registerbuttonOA(ActionEvent actionEvent) {
        String patientId = patientIDTF.getText();

        String name = patientNameTF.getText();

        int age = Integer.parseInt(ageTF.getText());

        String gender = genderTF.getText();

        String bloodGroup = bloodgroupTF.getText();

        Patient patient = new Patient(
                patientId,
                name,
                age,
                gender,
                bloodGroup);

        ArrayList<Patient> patientList = BinaryFileHelper.read("patients.bin");

        patientList.add(patient);

        BinaryFileHelper.write("patients.bin", patientList);

        System.out.println("Patient Registered Successfully!");
    }
}