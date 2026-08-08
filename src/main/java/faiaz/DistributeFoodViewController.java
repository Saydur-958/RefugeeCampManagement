package faiaz;

import com.example.refugeecampmanagement.AppendableObjectOutputStream;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Locale;

public class DistributeFoodViewController
{
    @javafx.fxml.FXML
    private TableColumn<Distribution, LocalDate> distributionDateTC;
    @javafx.fxml.FXML
    private TableColumn<Distribution,Boolean> saltTC;
    @javafx.fxml.FXML
    private TableColumn<Distribution,String> foodItemTC;
    @javafx.fxml.FXML
    private CheckBox oilCheckBox;
    @javafx.fxml.FXML
    private ComboBox<Integer> quantityCB;
    @javafx.fxml.FXML
    private TableColumn<Distribution,Boolean> oilTC;
    @javafx.fxml.FXML
    private CheckBox lentilsCheckBox;
    @javafx.fxml.FXML
    private ComboBox<String>shelterCB;
    @javafx.fxml.FXML
    private TableColumn<Distribution,Boolean> lentilsTC;
    @javafx.fxml.FXML
    private CheckBox saltCheckBox;
    @javafx.fxml.FXML
    private TableView<Distribution> distributionDataTV;
    @javafx.fxml.FXML
    private TableColumn<Distribution,String> roomTC;
    @javafx.fxml.FXML
    private ComboBox<String> roomNoCB;
    @javafx.fxml.FXML
    private ComboBox<String> foodItemCB;
    @javafx.fxml.FXML
    private CheckBox riceCheckBox;
    @javafx.fxml.FXML
    private TableColumn<Distribution,Integer> familyIDTC;
    @javafx.fxml.FXML
    private TableColumn<Distribution,Integer> quantityTC;
    @javafx.fxml.FXML
    private TableColumn<Distribution,String> shelterTC;
    @javafx.fxml.FXML
    private DatePicker dateOfDistributionDP;
    @javafx.fxml.FXML
    private TableColumn<Distribution,Boolean> riceTC;
    @javafx.fxml.FXML
    private TextField familyIDTF;

    ArrayList<Distribution>distributionArrayList;

    @javafx.fxml.FXML
    public void initialize() {
        distributionArrayList = new ArrayList<Distribution>();

        shelterCB.getItems().addAll("A","B","C","D","E");
        roomNoCB.getItems().addAll("A01","B02","C03","D04","E05");
        foodItemCB.getItems().addAll("Rice","Lentils","Oil","Salt","Sugar","Fish","Meat","Vegetables");
        quantityCB.getItems().addAll(1,2,3);

//        Distribution{" +
//            "familyID=" + familyID +
//                    ", quantity=" + quantity +
//                    ", shelter='" + shelter + '\'' +
//                    ", room='" + room + '\'' +
//                    ", foodItem='" + foodItem + '\'' +
//                    ", distributionDate=" + distributionDate +
//                    ", rice=" + rice +
//                    ", lentils=" + lentils +
//                    ", oil=" + oil +
//                    ", salt=" + salt +
//                    '}';


        familyIDTC.setCellValueFactory(new PropertyValueFactory<Distribution,Integer>("familyID"));
        quantityTC.setCellValueFactory(new PropertyValueFactory<Distribution,Integer>("quantity"));
        shelterTC.setCellValueFactory(new PropertyValueFactory<Distribution,String>("shelter"));
        roomTC.setCellValueFactory(new PropertyValueFactory<Distribution,String>("room"));
        foodItemTC.setCellValueFactory(new PropertyValueFactory<Distribution,String>("foodItem"));
        distributionDateTC.setCellValueFactory(new PropertyValueFactory<Distribution,LocalDate>("distributionDate"));
        riceTC.setCellValueFactory(new PropertyValueFactory<Distribution,Boolean>("rice"));
        lentilsTC.setCellValueFactory(new PropertyValueFactory<Distribution,Boolean>("lentils"));
        oilTC.setCellValueFactory(new PropertyValueFactory<Distribution,Boolean>("oil"));
        saltTC.setCellValueFactory(new PropertyValueFactory<Distribution,Boolean>("salt"));


    }

    @javafx.fxml.FXML
    public void distributeButtonOA(ActionEvent actionEvent) {
        Distribution d1 = new Distribution(
                Integer.parseInt(familyIDTF.getText()),
                quantityCB.getValue(),
                shelterCB.getValue(),
                roomNoCB.getValue(),
                foodItemCB.getValue(),
                dateOfDistributionDP.getValue(),
                riceCheckBox.isSelected(),
                lentilsCheckBox.isSelected(),
                oilCheckBox.isSelected(),
                saltCheckBox.isSelected()
        );

        distributionArrayList.add(d1);

        try{
            File f = new File("DistributionInfo.bin");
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

            oos.writeObject(d1);
            oos.close();
//            familyIDTF.clear();
//            familyHeadTF.clear();
        }
        catch (Exception e){
            //
        }

        Alert myAlert = new Alert(Alert.AlertType.INFORMATION);
        myAlert.setContentText("Distribution Successful And Data Added to Bin");
        myAlert.show();

    }

    @javafx.fxml.FXML
    public void loadDistributionDataButtonOA(ActionEvent actionEvent) {
        distributionDataTV.getItems().clear();

        try{
            File f = new File("DistributionInfo.bin");
            FileInputStream fis = new FileInputStream(f);
            ObjectInputStream ois = new ObjectInputStream(fis);
            while(true){
                distributionDataTV.getItems().add((Distribution) ois.readObject());
            }
        }
        catch (EOFException e) {
            //
        } catch (Exception e) {
            e.printStackTrace();
        }

    }




}
