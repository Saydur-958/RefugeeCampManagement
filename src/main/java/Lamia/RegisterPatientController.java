package Lamia;

import com.example.refugeecampmanagement.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.stage.Stage;
//mport org.w3c.dom.Node;
//import org.w3c.dom.Node;
import java.io.IOException;

public class RegisterPatientController {
    private Object mainPane;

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
    }
}