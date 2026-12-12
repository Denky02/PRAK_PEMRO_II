module PRAKTIKUM7 {

    requires java.sql;

    requires javafx.controls;
    requires javafx.fxml;

    opens application to javafx.fxml;

    exports application;
}
