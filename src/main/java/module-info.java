module com.example.refugeecampmanagement {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires java.xml;
//    requires com.example.refugeecampmanagement;



    opens com.example.refugeecampmanagement to javafx.fxml;

    exports com.example.refugeecampmanagement to javafx.graphics;
    opens Lamia to javafx.fxml;
}