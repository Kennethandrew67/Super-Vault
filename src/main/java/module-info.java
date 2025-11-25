module com.andrew.supervault {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.andrew.supervault to javafx.fxml;
    exports com.andrew.supervault;
}