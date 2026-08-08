package faiaz;

import javafx.event.ActionEvent;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.*;
import java.time.LocalDate;

public class ViewNewFamilyAndAssignedShelterController
{
    @javafx.fxml.FXML
    private TableView<Family> familyDataBinTableView;
    @javafx.fxml.FXML
    private TableColumn<Family, Integer> contactNumberBinTC;
    @javafx.fxml.FXML
    private TableColumn<Family,String> familyHeadBinTC;
    @javafx.fxml.FXML
    private TableColumn<Family, String> prevAddressBinTC;
    @javafx.fxml.FXML
    private TableColumn<Family,Integer> familyIdBinTC;
    @javafx.fxml.FXML
    private TableColumn<Family, Boolean> childElderlyDisabledBinTC;
    @javafx.fxml.FXML
    private TableColumn<Family, LocalDate> dateOfRegBinTC;
    @javafx.fxml.FXML
    private TableColumn<Family,Integer> familySizeBinTC;
    @javafx.fxml.FXML
    private TableColumn<Shelter,Integer> familyIdShelterBinTC;
    @javafx.fxml.FXML
    private TableColumn<Shelter,Integer> contactShelterBinTC;
    @javafx.fxml.FXML
    private TableColumn<Shelter,String> familyHeadShelterBinTC;
    @javafx.fxml.FXML
    private TableColumn<Shelter,LocalDate> dateOfAShelterBinTC;
    @javafx.fxml.FXML
    private TableColumn<Shelter,Integer> sizeShelterBinTC;
    @javafx.fxml.FXML
    private TableView<Shelter> shelterDataBinTV;
    @javafx.fxml.FXML
    private TableColumn<Shelter,String > roomNoShelterBinTC;
    @javafx.fxml.FXML
    private TableColumn<Shelter,String> assignedShelterShelterBinTC;
    @javafx.fxml.FXML
    private TableColumn<Shelter,Boolean> reqMedAsstShelterBinTC;

    @javafx.fxml.FXML
    public void initialize() {
        familyIdBinTC.setCellValueFactory(new PropertyValueFactory<Family,Integer>("familyId"));
        familyHeadBinTC.setCellValueFactory(new PropertyValueFactory<Family, String>("headOfFamily"));
        familySizeBinTC.setCellValueFactory(new PropertyValueFactory<Family,Integer>("sizeOfFamily"));
        contactNumberBinTC.setCellValueFactory(new PropertyValueFactory<Family,Integer>("contactNumber"));
        prevAddressBinTC.setCellValueFactory(new PropertyValueFactory<Family,String>("previousAddress"));
        dateOfRegBinTC.setCellValueFactory(new PropertyValueFactory<Family,LocalDate>("registrationDate"));
        childElderlyDisabledBinTC.setCellValueFactory(new PropertyValueFactory<Family,Boolean>("hasChildrenElderlyDisabled"));

        //int familyID, int familySize, int contactNum, String familyHead, String availableShelter, String roomNo, LocalDate dateOfAssign, boolean requiredMedicalAssistance)
        familyIdShelterBinTC.setCellValueFactory(new PropertyValueFactory<Shelter,Integer>("familyID"));
        sizeShelterBinTC.setCellValueFactory(new PropertyValueFactory<Shelter,Integer>("familySize"));
        contactShelterBinTC.setCellValueFactory(new PropertyValueFactory<Shelter,Integer>("contactNum"));
        familyHeadShelterBinTC.setCellValueFactory(new PropertyValueFactory<Shelter,String>("familyHead"));
        assignedShelterShelterBinTC.setCellValueFactory(new PropertyValueFactory<Shelter,String>("availableShelter"));
        roomNoShelterBinTC.setCellValueFactory(new PropertyValueFactory<Shelter,String>("roomNo"));
        dateOfAShelterBinTC.setCellValueFactory(new PropertyValueFactory<Shelter,LocalDate>("dateOfAssign"));
        reqMedAsstShelterBinTC.setCellValueFactory(new PropertyValueFactory<Shelter,Boolean>("requiredMedicalAssistance"));


    }

    @javafx.fxml.FXML
    public void loadFamilyInfoFromBinFileButtonOA(ActionEvent actionEvent) {
        familyDataBinTableView.getItems().clear();
        try{
            File f = new File("FamilyInfo.bin");
            FileInputStream fis = new FileInputStream(f);
            ObjectInputStream ois = new ObjectInputStream(fis);
            while(true){
              familyDataBinTableView.getItems().add((Family) ois.readObject());
            }
        }
        catch (EOFException e) {
            //
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @javafx.fxml.FXML
    public void loadShelterInfoFromBinFileButtonOA(ActionEvent actionEvent) {

        shelterDataBinTV.getItems().clear();
        try{
            File f = new File("ShelterInfo.bin");
            FileInputStream fis = new FileInputStream(f);
            ObjectInputStream ois = new ObjectInputStream(fis);
            while(true){
                shelterDataBinTV.getItems().add((Shelter) ois.readObject());
            }
        }
        catch (EOFException e) {
            //
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}