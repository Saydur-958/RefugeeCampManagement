module com.example.refugeecampmanagement {

    requires javafx.controls;
    requires javafx.fxml;
//    requires com.example.refugeecampmanagement;
    requires javafx.graphics;
    requires java.desktop;
//    requires com.example.refugeecampmanagement;
//    requires com.example.refugeecampmanagement;
//    requires com.example.refugeecampmanagement;
//    requires com.example.refugeecampmanagement;
//    requires com.example.refugeecampmanagement;
//    requires com.example.refugeecampmanagement;
//    requires com.example.refugeecampmanagement;
//    requires com.example.refugeecampmanagement;
//    requires com.example.refugeecampmanagement;
//    requires com.example.refugeecampmanagement;
//    requires com.example.refugeecampmanagement;
//    requires com.example.refugeecampmanagement;
//    requires com.example.refugeecampmanagement;
//   requires com.example.refugeecampmanagement;
//    requires com.example.refugeecampmanagement;

    opens com.rcms.rcms to javafx.fxml;
    opens com.rcms.rcms.securityofficer to javafx.fxml;
    opens com.rcms.rcms.reportanddataanalysisofficer to javafx.fxml;
    opens com.example.refugeecampmanagement to javafx.fxml;



    exports com.rcms.rcms;
    exports com.rcms.rcms.securityofficer;
    exports com.rcms.rcms.reportanddataanalysisofficer;
    exports com.example.refugeecampmanagement to javafx.graphics;
    opens Saydur to javafx.fxml;
    opens Lamia to javafx.fxml, javafx.base;
}