package faiaz;

import com.example.refugeecampmanagement.AppendableObjectOutputStream;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class CheckEntitlementViewController
{
    @javafx.fxml.FXML
    private TableColumn<Entitled,Boolean> hasChildOPregnantTC;
    @javafx.fxml.FXML
    private ComboBox<String> roomCB;
    @javafx.fxml.FXML
    private CheckBox disabledOrElderlyCheckBox;
    @javafx.fxml.FXML
    private TableColumn<Entitled, String> headOfFamilyTC;
    @javafx.fxml.FXML
    private TextField headOfFamilyTF;
    @javafx.fxml.FXML
    private TextField familyIDTF;
    @javafx.fxml.FXML
    private TableColumn<Entitled,Boolean> hasDisabledOrElderlyTC;
    @javafx.fxml.FXML
    private TextField entitleAmountTF;
    @javafx.fxml.FXML
    private TableColumn<Entitled, LocalDate> entitledDateTC;
    @javafx.fxml.FXML
    private ComboBox<String> shelterCB;
    @javafx.fxml.FXML
    private TableColumn<Entitled,String> roomTC;
    @javafx.fxml.FXML
    private TableColumn<Entitled,Integer> amountEntitled;
    @javafx.fxml.FXML
    private DatePicker entitledDateDP;
    @javafx.fxml.FXML
    private TableColumn<Entitled,Integer> familyIDTC;
    @javafx.fxml.FXML
    private CheckBox childOrPregnantCheckbox;
    @javafx.fxml.FXML
    private TableView<Entitled> entitledDataTV;
    @javafx.fxml.FXML
    private TableColumn<Entitled,String> shelterTC;
    @javafx.fxml.FXML
    private TableColumn<Entitled,String> categoryTC;
    @javafx.fxml.FXML
    private ComboBox<String> familyCategoryCB;

    ArrayList<Entitled>entitledArrayList;

    @javafx.fxml.FXML
    public void initialize() {
        entitledArrayList = new ArrayList<Entitled>();

        familyCategoryCB.getItems().addAll("Big","Medium","Small");
        shelterCB.getItems().addAll("A","B","C","D","E");
        roomCB.getItems().addAll("A01","B02","C03","D04","E05");

//        "familyID=" + familyID +
//                ", entitledAmount=" + entitledAmount +
//                ", headOfFamily='" + headOfFamily + '\'' +
//                ", familyCategory='" + familyCategory + '\'' +
//                ", shelter='" + shelter + '\'' +
//                ", roomNo='" + roomNo + '\'' +
//                ", childOrPregnant=" + childOrPregnant +
//                ", disabledOrElderly=" + disabledOrElderly +
//                ", entitledDate=" + entitledDate +
//                '}';

        familyIDTC.setCellValueFactory(new PropertyValueFactory<Entitled,Integer>("familyID"));
        amountEntitled.setCellValueFactory(new PropertyValueFactory<Entitled,Integer>("entitledAmount"));
        headOfFamilyTC.setCellValueFactory(new PropertyValueFactory<Entitled,String>("headOfFamily"));
        categoryTC.setCellValueFactory(new PropertyValueFactory<Entitled,String>("familyCategory"));
        shelterTC.setCellValueFactory(new PropertyValueFactory<Entitled,String>("shelter"));
        roomTC.setCellValueFactory(new PropertyValueFactory<Entitled,String>("roomNo"));
        hasChildOPregnantTC.setCellValueFactory(new PropertyValueFactory<Entitled,Boolean>("childOrPregnant"));
        hasDisabledOrElderlyTC.setCellValueFactory(new PropertyValueFactory<Entitled,Boolean>("disabledOrElderly"));
        entitledDateTC.setCellValueFactory(new PropertyValueFactory<Entitled,LocalDate>("entitledDate"));

    }

    @javafx.fxml.FXML
    public void entitleButtonOnAction(ActionEvent actionEvent) {
        Entitled e1 = new Entitled(
                Integer.parseInt(familyIDTF.getText()),
                Integer.parseInt(entitleAmountTF.getText()),
                headOfFamilyTF.getText(),
                familyCategoryCB.getValue(),
                shelterCB.getValue(),
                roomCB.getValue(),
                childOrPregnantCheckbox.isSelected(),
                disabledOrElderlyCheckBox.isSelected(),
                entitledDateDP.getValue()
        );

        entitledArrayList.add(e1);

        try{
            File f = new File("EntitledInfo.bin");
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

            oos.writeObject(e1);
            oos.close();
        }
        catch (Exception e){
            //
        }

        Alert myAlert = new Alert(Alert.AlertType.INFORMATION);
        myAlert.setContentText("Entitlement Successful And Data Added to Bin");
        myAlert.show();
    }

    @javafx.fxml.FXML
    public void loadDataButtonOA(ActionEvent actionEvent) {
        entitledDataTV.getItems().clear();

        try{
            File f = new File("EntitledInfo.bin");
            FileInputStream fis = new FileInputStream(f);
            ObjectInputStream ois = new ObjectInputStream(fis);
            while(true){
                entitledDataTV.getItems().add((Entitled) ois.readObject());
            }
        }
        catch (EOFException e) {
            //
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


}