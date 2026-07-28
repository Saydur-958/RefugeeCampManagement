module com.example.refugeecampmanagement {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.refugeecampmanagement to javafx.fxml;
    exports com.example.refugeecampmanagement;
}