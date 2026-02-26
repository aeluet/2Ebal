module com.azterketa {
    requires transitive javafx.graphics;
    requires javafx.controls;
    requires javafx.fxml;

    opens com.azterketa to javafx.fxml;
    exports com.azterketa;
}
