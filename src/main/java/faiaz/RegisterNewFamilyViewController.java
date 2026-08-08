package faiaz;

import com.example.refugeecampmanagement.AppendableObjectOutputStream;
import com.example.refugeecampmanagement.HelloApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.time.LocalDate;
import java.util.ArrayList;

public class RegisterNewFamilyViewController
{
    ArrayList<Family> familyArrayList ;
    @javafx.fxml.FXML
    private ComboBox<Integer> sizeOfFamilyCB;
    @javafx.fxml.FXML
    private TableColumn<Family, String> familyHeadTC;
    @javafx.fxml.FXML
    private ComboBox<Integer> sizeOfFamilyForFilterCB;
    @javafx.fxml.FXML
    private TextField headOfFamilyTF;
    @javafx.fxml.FXML
    private TextField familyIdTF;
    @javafx.fxml.FXML
    private CheckBox hasChildElderDisabledCheckBox;
    @javafx.fxml.FXML
    private DatePicker dateOfRegDP;
    @javafx.fxml.FXML
    private TableColumn<Family, Integer> familySizeTC;
    @javafx.fxml.FXML
    private TableColumn<Family, LocalDate> dateOfRegTC;
    @javafx.fxml.FXML
    private TextField contactNumberTF;
    @javafx.fxml.FXML
    private TableView<Family> familyDataTableView;
    @javafx.fxml.FXML
    private TableColumn<Family, Integer> contactNumberTC;
    @javafx.fxml.FXML
    private CheckBox hasChildElderDisabledForFilterCheckBox;
    @javafx.fxml.FXML
    private TableColumn<Family, Boolean> childElderlyDisabledTC;
    @javafx.fxml.FXML
    private TableColumn<Family, String> prevAddressTC;
    @javafx.fxml.FXML
    private TextField prevAddressTF;
    @javafx.fxml.FXML
    private TableColumn<Family, Integer> familyIdTC;

    @javafx.fxml.FXML
    public void initialize() {
        familyArrayList = new ArrayList<Family>();
        sizeOfFamilyCB.getItems().addAll(1,2,3,4,5);
        sizeOfFamilyForFilterCB.getItems().addAll(1,2,3,4,5);

        //int familyId, int contactNumber, int sizeOfFamily, String headOfFamily, String previousAddress, LocalDate registrationDate, boolean hasChildrenElderlyDisabled
        familyIdTC.setCellValueFactory(new PropertyValueFactory<Family,Integer>("familyId"));
        familyHeadTC.setCellValueFactory(new PropertyValueFactory<Family, String>("headOfFamily"));
        familySizeTC.setCellValueFactory(new PropertyValueFactory<Family,Integer>("sizeOfFamily"));
        contactNumberTC.setCellValueFactory(new PropertyValueFactory<Family,Integer>("contactNumber"));
        prevAddressTC.setCellValueFactory(new PropertyValueFactory<Family,String>("previousAddress"));
        dateOfRegTC.setCellValueFactory(new PropertyValueFactory<Family,LocalDate>("registrationDate"));
        childElderlyDisabledTC.setCellValueFactory(new PropertyValueFactory<Family,Boolean>("hasChildrenElderlyDisabled"));


    }

    @javafx.fxml.FXML
    public void regNewFamilyButtonOA(ActionEvent actionEvent) {
        //int familyId, int contactNumber, int sizeOfFamily, String headOfFamily, String previousAddress, LocalDate registrationDate, boolean hasChildrenElderlyDisabled
        Family f1 = new Family(
             Integer.parseInt(familyIdTF.getText()),
                Integer.parseInt(contactNumberTF.getText()),
                sizeOfFamilyCB.getValue(),
                headOfFamilyTF.getText(),
                prevAddressTF.getText(),
                dateOfRegDP.getValue(),
                hasChildElderDisabledCheckBox.isSelected()
        );
        familyArrayList.add(f1);
        familyDataTableView.getItems().addAll(f1);
        Alert myAlert = new Alert(Alert.AlertType.INFORMATION);
        myAlert.setContentText("Family Added");
        myAlert.show();

    }

    @javafx.fxml.FXML
    public void applyFilterButtonOA(ActionEvent actionEvent) {
        familyDataTableView.getItems().clear();
        for(Family f2 : familyArrayList){
            if(f2.getSizeOfFamily() == sizeOfFamilyForFilterCB.getValue() && f2.isHasChildrenElderlyDisabled()==hasChildElderDisabledForFilterCheckBox.isSelected())
                familyDataTableView.getItems().add(f2);
        }

    }


    @javafx.fxml.FXML
    public void goBackButtonOA(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/faiaz/ShelterManagementOfficerView.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        //Stage stage = new Stage();
        Stage stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        stage.setTitle("Shelter Management Office");
        stage.setScene(scene);
        stage.show();
    }

    @javafx.fxml.FXML
    public void saveFamilyInfoToBinFileButtonOA(ActionEvent actionEvent) {
        try{
            File f = new File("FamilyInfo.bin");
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

            for(Family fa : familyArrayList){
                oos.writeObject(fa);
            }
            oos.close();
        }
        catch (Exception e){
            e.printStackTrace();
        }


    }
}