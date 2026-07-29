module com.rcms.rcms {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.rcms.rcms to javafx.fxml;
    opens com.rcms.rcms.securityofficer to javafx.fxml;
    opens com.rcms.rcms.reportanddataanalysisofficer to javafx.fxml;
    opens com.example.refugeecampmanagement to javafx.fxml;
    //opens com.example.refugeecampmanagement.faiaz to javafx.fxml;

    exports com.rcms.rcms;
    exports com.rcms.rcms.securityofficer;
    exports com.rcms.rcms.reportanddataanalysisofficer;
    exports com.example.refugeecampmanagement to javafx.graphics;
    opens faiaz to javafx.fxml;

}