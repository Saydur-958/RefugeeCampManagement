package faiaz;

import com.example.refugeecampmanagement.AppendableObjectOutputStream;
import javafx.event.ActionEvent;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;

import java.io.File;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;

public class AssignShelterViewController
{
    ArrayList<Shelter> shelterList;
    @javafx.fxml.FXML
    private ComboBox<String> roomNoCB;
    @javafx.fxml.FXML
    private DatePicker dateOfAssigningDP;
    @javafx.fxml.FXML
    private TextField assignedFamilyContactNumberTF;
    @javafx.fxml.FXML
    private CheckBox requiresMediAssistanceCheckBox;
    @javafx.fxml.FXML
    private TextField assignedFamilyHeadNameTF;
    @javafx.fxml.FXML
    private TextField idOfAssignedFamilyTF;
    @javafx.fxml.FXML
    private ComboBox<Integer> assignedFamilySizeCB;
    @javafx.fxml.FXML
    private ComboBox<String> availableShelterCB;

    @javafx.fxml.FXML
    public void initialize() {
        shelterList = new ArrayList<Shelter>();
        assignedFamilySizeCB.getItems().addAll(1,2,3,4,5);
        availableShelterCB.getItems().addAll("A","B","C","D","E");
        roomNoCB.getItems().addAll("A01","B02","C03","D04","E05");


    }

    @javafx.fxml.FXML
    public void assignShelterButtonOA(ActionEvent actionEvent) {
        //int familyID, int familySize, int contactNum, String familyHead, String availableShelter, String roomNo, LocalDate dateOfAssign, boolean requiredMedicalAssistance)
        Shelter s = new Shelter(
                Integer.parseInt(idOfAssignedFamilyTF.getText()),
                assignedFamilySizeCB.getValue(),
                Integer.parseInt(assignedFamilyContactNumberTF.getText()),
                assignedFamilyHeadNameTF.getText(),
                availableShelterCB.getValue(),
                roomNoCB.getValue(),
                dateOfAssigningDP.getValue(),
                requiresMediAssistanceCheckBox.isSelected()
        );
        shelterList.add(s);
        idOfAssignedFamilyTF.clear();
        assignedFamilyContactNumberTF.clear();
        assignedFamilyHeadNameTF.clear();
    }

    @javafx.fxml.FXML
    public void saveDataInBinFileButtonOA(ActionEvent actionEvent) {
        try{
            File f = new File("ShelterInfo.bin");

            FileOutputStream fos = new FileOutputStream(f);
            ObjectOutputStream oos = new ObjectOutputStream(fos);

//            FileOutputStream fos = null;
//            ObjectOutputStream oos = null;
//            if(f.exists()){
//                fos = new FileOutputStream(f, true);
//                oos = new AppendableObjectOutputStream(fos);
//            }
//            else{
//                fos = new FileOutputStream(f);
//                oos = new ObjectOutputStream(fos);
//            }
            for(Shelter sl : shelterList){
                oos.writeObject(sl);
            }
            oos.close();
        }
        catch (Exception e){
            //
        }
    }
}