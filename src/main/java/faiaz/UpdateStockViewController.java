package faiaz;

import com.example.refugeecampmanagement.AppendableObjectOutputStream;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class UpdateStockViewController
{
    @javafx.fxml.FXML
    private ComboBox<String> unitCB;
    @javafx.fxml.FXML
    private TextField foodItemTF;
    @javafx.fxml.FXML
    private TextField currentStockTF;
    @javafx.fxml.FXML
    private TableColumn<Update,Integer> currentStockTC;
    @javafx.fxml.FXML
    private TableColumn<Update,String> operationTC;
    @javafx.fxml.FXML
    private DatePicker updateDateDP;
    @javafx.fxml.FXML
    private TableColumn<Update,String> unitTC;
    @javafx.fxml.FXML
    private TableColumn<Update, LocalDate> updateDateTC;
    @javafx.fxml.FXML
    private TextField sourceOrSupplierTF;
    @javafx.fxml.FXML
    private TableColumn<Update,Integer> quantityTC;
    @javafx.fxml.FXML
    private TextField quantityTF;
    @javafx.fxml.FXML
    private TableColumn<Update,String> sourceTC;
    @javafx.fxml.FXML
    private ComboBox<String> operationCB;
    @javafx.fxml.FXML
    private TableColumn<Update,String> itemTC;
    @javafx.fxml.FXML
    private TableView<Update> updatedStockTV;

    ArrayList<Update>updateArrayList;


    @javafx.fxml.FXML
    public void initialize() {
        updateArrayList =new ArrayList<Update>();

        unitCB.getItems().addAll("Kilogram","gram");
        operationCB.getItems().addAll("Added","Removed");


//        "foodItem='" + foodItem + '\'' +
//                ", unit='" + unit + '\'' +
//                ", operation='" + operation + '\'' +
//                ", source='" + source + '\'' +
//                ", currentStock=" + currentStock +
//                ", quantity=" + quantity +
//                ", updateDate=" + updateDate +
//                '}

        itemTC.setCellValueFactory(new PropertyValueFactory<Update,String>("foodItem"));
        unitTC.setCellValueFactory(new PropertyValueFactory<Update,String>("unit"));
        operationTC.setCellValueFactory(new PropertyValueFactory<Update,String>("operation"));
        sourceTC.setCellValueFactory(new PropertyValueFactory<Update,String>("source"));
        currentStockTC.setCellValueFactory(new PropertyValueFactory<Update,Integer>("currentStock"));
        quantityTC.setCellValueFactory(new PropertyValueFactory<Update,Integer>("quantity"));
        updateDateTC.setCellValueFactory(new PropertyValueFactory<Update,LocalDate>("updateDate"));



    }

    @javafx.fxml.FXML
    public void loadUpdatedStockButtonOA(ActionEvent actionEvent) {
        updatedStockTV.getItems().clear();

        try{
            File f = new File("UpdatedStockInfo.bin");
            FileInputStream fis = new FileInputStream(f);
            ObjectInputStream ois = new ObjectInputStream(fis);
            while(true){
                updatedStockTV.getItems().add((Update) ois.readObject());
            }
        }
        catch (EOFException e) {
            //
        } catch (Exception e) {
            e.printStackTrace();
        }


    }


    @javafx.fxml.FXML
    public void updateStockButtonOA(ActionEvent actionEvent) {
        Update u1 = new Update(
                foodItemTF.getText(),
                unitCB.getValue(),
                operationCB.getValue(),
                sourceOrSupplierTF.getText(),
                Integer.parseInt(currentStockTF.getText()),
                Integer.parseInt(quantityTF.getText()),
                updateDateDP.getValue()

        );

        updateArrayList.add(u1);

        try{
            File f = new File("UpdatedStockInfo.bin");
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
            oos.writeObject(u1);
            oos.close();
        }
        catch (Exception e){
            //
        }

        Alert myAlert = new Alert(Alert.AlertType.INFORMATION);
        myAlert.setContentText("Stock Updated Successfully And Data Added to Bin");
        myAlert.show();


    }
}