package Saydur;

import com.example.refugeecampmanagement.AppendableObjectOutputStream;
import javafx.beans.Observable;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.chart.PieChart;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.*;

public class U2G1_RefugeeRegistrationOfficerDashBoardController
{
    @javafx.fxml.FXML
    private TableColumn<RefugeeSaydur, Integer> RefugeeFamilySizeTC;
    @javafx.fxml.FXML
    private TextField RefugeeAge;
    @javafx.fxml.FXML
    private TableColumn<RefugeeSaydur, String> RefugeeNationalityTC;
    @javafx.fxml.FXML
    private TextField RefugeeName;
    @javafx.fxml.FXML
    private TableColumn<RefugeeSaydur, String> RefugeeNameTC;
    @javafx.fxml.FXML
    private TextField RefugeeNationality;
    @javafx.fxml.FXML
    private TableColumn<RefugeeSaydur, String> RefugeeGenderTC;
    @javafx.fxml.FXML
    private TableView<RefugeeSaydur> RefugeeTV;
    @javafx.fxml.FXML
    private ComboBox<String> RefugeeGender;
    @javafx.fxml.FXML
    private TextField RefugeeFamilySize;
    @javafx.fxml.FXML
    private TableColumn<RefugeeSaydur, Integer> RefugeeAgeTC;

    private int Age, FamilySize;
    private String Name, Gender, Nationality;
    @javafx.fxml.FXML
    private PieChart RefugeePieChart;

    @javafx.fxml.FXML
    public void initialize() {

        RefugeeGender.getItems().addAll("Male", "Female","Other");

        RefugeeNameTC.setCellValueFactory(new PropertyValueFactory<>("Name"));
        RefugeeAgeTC.setCellValueFactory(new PropertyValueFactory<>("Age"));
        RefugeeGenderTC.setCellValueFactory(new PropertyValueFactory<>("Gender"));
        RefugeeNationalityTC.setCellValueFactory(new PropertyValueFactory<>("Nationality"));
        RefugeeFamilySizeTC.setCellValueFactory(new PropertyValueFactory<>("FamilySize"));


    }

    @javafx.fxml.FXML
    public void U2G5OA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void U2G4OA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void U2G7OA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void U2G6OA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void U2G1OA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void U2G3OA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void U2G2OA(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/Saydur/U2G2-CaptureAndVerifyBio-View.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        //Stage stage = new Stage();
        Stage stage = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.show();
    }

    @javafx.fxml.FXML
    public void U2G8OA(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void LoadRefugeeOA(ActionEvent actionEvent) {
        RefugeeTV.getItems().clear();
        try {

            File file = new File("RefugeeList.bin");
            if (!file.exists()) {
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Alrt");
                alert.setContentText("No Refugee Created yet");
                return;
            }

            FileInputStream fis = new FileInputStream(file);
            ObjectInputStream ois = new ObjectInputStream(fis);

            while (true) {
                try {
                    RefugeeSaydur r = (RefugeeSaydur) ois.readObject();
                    RefugeeTV.getItems().addAll(r);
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
    public void AddNewRefugeeOA(ActionEvent actionEvent) {
        try {
            RefugeeSaydur rs = new RefugeeSaydur (
                    Integer.parseInt(RefugeeAge.getText()),
                    Integer.parseInt(RefugeeFamilySize.getText()),
                    RefugeeName.getText(),
                    RefugeeGender.getValue(),
                    RefugeeNationality.getText()

            );

            RefugeeAge.clear();
            RefugeeFamilySize.clear();
            RefugeeName.clear();
            RefugeeNationality.clear();

            File f = new File("RefugeeList.bin");
            FileOutputStream fos = null;
            ObjectOutputStream oos = null;

            if (f.exists()) {
                fos = new FileOutputStream(f, true);
                oos = new AppendableObjectOutputStream(fos);
                oos.writeObject(rs);
            } else {
                fos = new FileOutputStream(f);
                oos = new ObjectOutputStream(fos);

                oos.writeObject(rs);
            }
            oos.close();
        } catch (Exception e) {
            System.out.println("Error found " + e);
        }
    }

    @javafx.fxml.FXML
    public void LoadPieChartOA(ActionEvent actionEvent) {
        int maleCount = 0;
        int femaleCount = 0;
        int otherCount = 0;

        try {
            File file = new File("RefugeeList.bin");
            if (!file.exists()) {
                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Alrt");
                alert.setContentText("No Refugee Created yet");
                return;
            }

            FileInputStream fis = new FileInputStream(file);
            ObjectInputStream ois = new ObjectInputStream(fis);

            while (true) {
                try{
                    RefugeeSaydur ref = (RefugeeSaydur) ois.readObject();
                    if (ref.getGender().equals("Male")) {
                        maleCount++;
                    } else if (ref.getGender().equals("Female")) {
                        femaleCount++;
                    } else {
                        otherCount++;
                    }
                } catch (EOFException a) {
                    System.out.println("Done reading the FILE!");
                    break;
                }
            }

        } catch (Exception e) {
            System.out.println("Error found " + e);
        }
        ObservableList<PieChart.Data> pieChartData = FXCollections.observableArrayList(
                new PieChart.Data("Male (" + maleCount + ")", maleCount),
                new PieChart.Data("Female (" + femaleCount + ")", femaleCount)

        );
        if (otherCount > 0) {
            pieChartData.add(new PieChart.Data("Other (" + otherCount + ")", otherCount));
        }

        RefugeePieChart.setData(pieChartData);
    }
}