module com.example.registro_app {
    requires javafx.controls;
    requires javafx.fxml;
    requires static lombok;


    opens com.example.registro_app.controllers to javafx.fxml;
    exports com.example.registro_app;
}