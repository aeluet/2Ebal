module com.azterketa {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.azterketa to javafx.fxml;
    exports com.azterketa;
}
