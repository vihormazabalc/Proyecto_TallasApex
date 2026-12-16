module org.example.tallasapex {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    exports org.example;
    opens org.example.controller to javafx.fxml, javafx.base;
}
