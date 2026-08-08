package faiaz;

import com.example.refugeecampmanagement.AppendableObjectOutputStream;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class TransferShelterViewController
{
    @javafx.fxml.FXML
    private TableColumn<Transfer,String> prevShelterTC;
    @javafx.fxml.FXML
    private TableColumn<Transfer,String> familyHeadTC;
    @javafx.fxml.FXML
    private TableColumn<Transfer,String> newShelterTC;
    @javafx.fxml.FXML
    private TextField familyIDTF;
    @javafx.fxml.FXML
    private TextField familyHeadTF;
    @javafx.fxml.FXML
    private ComboBox<String> currentShelterCB;
    @javafx.fxml.FXML
    private DatePicker transferDateDP;
    @javafx.fxml.FXML
    private ComboBox<String> currentRoomCB;
    @javafx.fxml.FXML
    private TableColumn<Transfer,String> newRoomTC;
    @javafx.fxml.FXML
    private TableView<Transfer> transferDataBinTV;
    @javafx.fxml.FXML
    private TableColumn<Transfer,String> prevRoomTC;
    @javafx.fxml.FXML
    private ComboBox<String> newShelterCB;
    @javafx.fxml.FXML
    private TableColumn<Transfer,Integer> familyIDTC;
    @javafx.fxml.FXML
    private ComboBox<String> newRoomCB;
    ArrayList<Transfer>transferList;
    @javafx.fxml.FXML
    private TableColumn<Transfer,LocalDate> dateOfTransferTC;
    @javafx.fxml.FXML
    private AnchorPane transferShleterdashboardAnchorPane;

    @javafx.fxml.FXML
    public void initialize() {
        transferList = new ArrayList<Transfer>();
        currentShelterCB.getItems().addAll("A","B","C","D","E");
        newShelterCB.getItems().addAll("A","B","C","D","E");
        currentRoomCB.getItems().addAll("A01","B02","C03","D04","E05");
        newRoomCB.getItems().addAll("A01","B02","C03","D04","E05");

//        "familyID=" + familyID +
//                ", familyHead='" + familyHead + '\'' +
//                ", currentShelter='" + currentShelter + '\'' +
//                ", currentRoom='" + currentRoom + '\'' +
//                ", newShelter='" + newShelter + '\'' +
//                ", newRoom='" + newRoom + '\'' +
//                ", transferDate=" + transferDate +
//                '}';
        familyIDTC.setCellValueFactory(new PropertyValueFactory<Transfer,Integer>("familyID"));
        familyHeadTC.setCellValueFactory(new PropertyValueFactory<Transfer,String>("familyHead"));
        prevRoomTC.setCellValueFactory(new PropertyValueFactory<Transfer,String>("currentRoom"));
        newRoomTC.setCellValueFactory(new PropertyValueFactory<Transfer,String>("newRoom"));
        prevShelterTC.setCellValueFactory(new PropertyValueFactory<Transfer,String>("currentShelter"));
        newShelterTC.setCellValueFactory(new PropertyValueFactory<Transfer,String>("currentShelter"));
        dateOfTransferTC.setCellValueFactory(new PropertyValueFactory<Transfer,LocalDate>("transferDate"));
    }


    @javafx.fxml.FXML
    public void transferButtonOA(ActionEvent actionEvent) {
        Transfer t1 = new Transfer(
                Integer.parseInt(familyIDTF.getText()),
                familyHeadTF.getText(),
                currentShelterCB.getValue(),
                currentRoomCB.getValue(),
                newShelterCB.getValue(),
                newRoomCB.getValue(),
                transferDateDP.getValue()
        );

        transferList.add(t1);
//        familyIDTF.clear();
//        familyHeadTF.clear();

        try{
            File f = new File("TransferInfo.bin");
            FileOutputStream fos = null;
            ObjectOutputStream oos = null;
            if(f.exists()){
                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);
            }
            else{
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }

            oos.writeObject(t1);
            oos.close();
//            familyIDTF.clear();
//            familyHeadTF.clear();
        }
        catch (Exception e){
            //
        }

        Alert myAlert = new Alert(Alert.AlertType.INFORMATION);
        myAlert.setContentText("Transfer Successful And Data Added to Bin");
        myAlert.show();
    }


    @javafx.fxml.FXML
    public void loadTransferDataButtonOA(ActionEvent actionEvent) {
        transferDataBinTV.getItems().clear();

        try{
            File f = new File("TransferInfo.bin");
            FileInputStream fis = new FileInputStream(f);
            ObjectInputStream ois = new ObjectInputStream(fis);
            while(true){
                transferDataBinTV.getItems().add((Transfer) ois.readObject());
            }
        }
        catch (EOFException e) {
            //
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}