package Saydur;

import com.example.refugeecampmanagement.AppendableObjectOutputStream;
import com.example.refugeecampmanagement.UserSignUp;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.*;
import java.time.LocalDate;

public class U1G2_FoodAndSupplyInventoryController {
    @javafx.fxml.FXML
    private TableColumn<IncomingShipment, String> IncomingProductTC;
    @javafx.fxml.FXML
    private TableColumn<IncomingShipment, LocalDate> IncomingDateTC;
    @javafx.fxml.FXML
    private TableColumn<IncomingShipment, String> PurchaseOrderTC;
    @javafx.fxml.FXML
    private TableColumn<IncomingShipment, String> RecievingStaffTC;
    @javafx.fxml.FXML
    private TableColumn<IncomingShipment, String> SupplierTC;
    @javafx.fxml.FXML
    private TableView<IncomingShipment> IncomingShipmentTV;
    @javafx.fxml.FXML
    private TextField PurOrderTF;
    @javafx.fxml.FXML
    private TextField IncProductTF;
    @javafx.fxml.FXML
    private TextField SupplierTF;
    @javafx.fxml.FXML
    private DatePicker IncDateDP;
    @javafx.fxml.FXML
    private TextField RecStaff;


    @javafx.fxml.FXML
    public void initialize() {
        IncomingProductTC.setCellValueFactory(new PropertyValueFactory<>("IncProduct"));
        SupplierTC.setCellValueFactory(new PropertyValueFactory<>("Supplier"));
        PurchaseOrderTC.setCellValueFactory(new PropertyValueFactory<>("PurOrder"));
        RecievingStaffTC.setCellValueFactory(new PropertyValueFactory<>("RecStaff"));
        IncomingDateTC.setCellValueFactory(new PropertyValueFactory<>("IncDate"));
    }

    @javafx.fxml.FXML
    public void U1G2_BackOA(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/Saydur/U1G1-CampAdminDashBoard-View.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        //Stage stage = new Stage();
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();
    }

    @javafx.fxml.FXML
    public void LoadTVOA(ActionEvent actionEvent) {
        IncomingShipmentTV.getItems().clear();
        try {
            File file = new File("IncomingShipment.bin");
            if (!file.exists()) {
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Alrt");
                alert.setContentText("No Shipment Created yet");
                return;
            }

            FileInputStream fis = new FileInputStream(file);
            ObjectInputStream ois = new ObjectInputStream(fis);

            while (true) {
                try {
                    IncomingShipment incShi = (IncomingShipment) ois.readObject();
                    IncomingShipmentTV.getItems().addAll(incShi);
                } catch (EOFException e) {

                    ois.close();
                    System.out.println("File done reading Successfully");
                }

            }


        } catch (Exception e) {
            System.out.println("Error found " + e);
        }
    }

    @javafx.fxml.FXML
    public void SubmitUpdateOA(ActionEvent actionEvent) {
        try {
            IncomingShipment is = new IncomingShipment(
                    IncProductTF.getText(),
                    SupplierTF.getText(),
                    PurOrderTF.getText(),
                    RecStaff.getText(),
                    IncDateDP.getValue()

            );

            IncProductTF.clear();
            SupplierTF.clear();
            PurOrderTF.clear();
            RecStaff.clear();

            File f = new File("IncomingShipment.bin");
            FileOutputStream fos = null;
            ObjectOutputStream oos = null;
            if (f.exists()) {
                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);
                oos.writeObject(is);
            } else {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);

                oos.writeObject(is);
            }
            oos.close();
        } catch (Exception e) {
            System.out.println("Error found " + e);
        }
    }
}