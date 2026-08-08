package faiaz;

import com.example.refugeecampmanagement.AppendableObjectOutputStream;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class RemoveFamilyViewController
{

    @javafx.fxml.FXML
    private TableView<Shelter> shelterDataBinTV;
    @javafx.fxml.FXML
    private TableColumn<Shelter,Integer> familyIdShelterBinTC;
    @javafx.fxml.FXML
    private TableColumn<Shelter,String > roomNoShelterBinTC;
    @javafx.fxml.FXML
    private TableColumn<Shelter,Integer> contactShelterBinTC;
    @javafx.fxml.FXML
    private TableColumn<Shelter,String> assignedShelterShelterBinTC;
    @javafx.fxml.FXML
    private TableColumn<Shelter,String> familyHeadShelterBinTC;
    @javafx.fxml.FXML
    private TableColumn<Shelter,LocalDate> dateOfAShelterBinTC;
    @javafx.fxml.FXML
    private TableColumn<Shelter,Integer> sizeShelterBinTC;
    @javafx.fxml.FXML
    private ComboBox<Integer> sizeOfFamilyCB;
    @javafx.fxml.FXML
    private TextField headOfFamilyTF;
    @javafx.fxml.FXML
    private TextField familyIDTF;
    @javafx.fxml.FXML
    private CheckBox transferedFromShelterCheckBox;
    @javafx.fxml.FXML
    private CheckBox leavingPermanentCheckBox;
    @javafx.fxml.FXML
    private ComboBox<String> shelterCB;
    @javafx.fxml.FXML
    private ComboBox<String> roomNoCB;
    @javafx.fxml.FXML
    private DatePicker removalDateDP;


    @javafx.fxml.FXML
    private TableColumn<Remove,String> headOfFamilyTC;
    @javafx.fxml.FXML
    private TableColumn<Remove, String> roomNoTC;
    @javafx.fxml.FXML
    private TableColumn<Remove,Boolean> transferShelterTC;
    @javafx.fxml.FXML
    private TableColumn<Remove,Boolean> leftPermanentlyTC;
    @javafx.fxml.FXML
    private TableColumn<Remove,Integer> familyIDTC;
    @javafx.fxml.FXML
    private TableView<Remove> removedShelterDataBinTV;
    @javafx.fxml.FXML
    private TableColumn<Remove,LocalDate> dateOfRemovalTC;
    @javafx.fxml.FXML
    private TableColumn<Remove,String> shelterTC;

    ArrayList<Remove>removalList;

    @javafx.fxml.FXML
    public void initialize() {
        removalList = new ArrayList<Remove>();
        sizeOfFamilyCB.getItems().addAll(1,2,3,4,5);
        shelterCB.getItems().addAll("A","B","C","D","E");
        roomNoCB.getItems().addAll("A01","B02","C03","D04","E05");


        familyIdShelterBinTC.setCellValueFactory(new PropertyValueFactory<Shelter,Integer>("familyID"));
        sizeShelterBinTC.setCellValueFactory(new PropertyValueFactory<Shelter,Integer>("familySize"));
        contactShelterBinTC.setCellValueFactory(new PropertyValueFactory<Shelter,Integer>("contactNum"));
        familyHeadShelterBinTC.setCellValueFactory(new PropertyValueFactory<Shelter,String>("familyHead"));
        assignedShelterShelterBinTC.setCellValueFactory(new PropertyValueFactory<Shelter,String>("availableShelter"));
        roomNoShelterBinTC.setCellValueFactory(new PropertyValueFactory<Shelter,String>("roomNo"));
        dateOfAShelterBinTC.setCellValueFactory(new PropertyValueFactory<Shelter,LocalDate>("dateOfAssign"));

//        "familyID=" + familyID +
//                ", headOfFamily='" + headOfFamily + '\'' +
//                ", shelter='" + shelter + '\'' +
//                ", roomNo='" + roomNo + '\'' +
//                ", leavingPermanently=" + leavingPermanently +
//                ", transferShelter=" + transferShelter +
//                ", dateOfRemoval=" + dateOfRemoval +
//                '}';
        familyIDTC.setCellValueFactory(new PropertyValueFactory<Remove,Integer>("familyID"));
        headOfFamilyTC.setCellValueFactory(new PropertyValueFactory<Remove,String>("headOfFamily"));
        roomNoTC.setCellValueFactory(new PropertyValueFactory<Remove,String>("roomNo"));
        shelterTC.setCellValueFactory(new PropertyValueFactory<Remove,String>("shelter"));
        leftPermanentlyTC.setCellValueFactory(new PropertyValueFactory<Remove,Boolean>("leavingPermanently"));
        transferShelterTC.setCellValueFactory(new PropertyValueFactory<Remove,Boolean>("transferShelter"));
        dateOfRemovalTC.setCellValueFactory(new PropertyValueFactory<Remove,LocalDate>("dateOfRemoval"));




    }

    @javafx.fxml.FXML
    public void showAssignedFamilyDataButtonOA(ActionEvent actionEvent) {
        try{
            File f = new File("ShelterInfo.bin");
            FileInputStream fis = new FileInputStream(f);
            ObjectInputStream ois = new ObjectInputStream(fis);
            while(true){
                shelterDataBinTV.getItems().add((Shelter) ois.readObject());
            }
        }
        catch (Exception e) {
            //
        }


    }

    @javafx.fxml.FXML
    public void removeFamilyDataButtonOA(ActionEvent actionEvent) {
        Remove r = new Remove(
                Integer.parseInt(familyIDTF.getText()),
                sizeOfFamilyCB.getValue(),
                headOfFamilyTF.getText(),
                shelterCB.getValue(),
                roomNoCB.getValue(),
                leavingPermanentCheckBox.isSelected(),
                transferedFromShelterCheckBox.isSelected(),
                removalDateDP.getValue()
        );
        removalList.add(r);

        try {

            File f = new File("RemovedInfo.bin");

            FileOutputStream fos;
            ObjectOutputStream oos;

            if (f.exists() && f.length() > 0) {
                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);
            }
            else {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);
            }

            oos.writeObject(r);
            oos.close();

            familyIDTF.clear();
            headOfFamilyTF.clear();
            Alert myAlert = new Alert(Alert.AlertType.INFORMATION);
            myAlert.setContentText("Removal Successful And Data Added to Bin");
            myAlert.show();


        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }



    @javafx.fxml.FXML
    public void loadRemovedFamilyDataFromBinButtonOA(ActionEvent actionEvent) {
        removedShelterDataBinTV.getItems().clear();

        try {
            File f = new File("RemovedInfo.bin");

            FileInputStream fis = new FileInputStream(f);
            ObjectInputStream ois = new ObjectInputStream(fis);

            while (true) {
                removedShelterDataBinTV.getItems().add((Remove) ois.readObject());
            }

        } catch (EOFException e) {
            //
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}