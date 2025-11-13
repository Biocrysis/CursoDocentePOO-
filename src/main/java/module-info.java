module com.uriel.proyectofinalconinterfaz {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires com.google.gson;


    opens com.uriel.proyectofinalconinterfaz to javafx.fxml;
    exports com.uriel.proyectofinalconinterfaz;
    exports com.uriel.controllers;
    opens com.uriel.controllers to javafx.fxml;
    exports com.uriel.views;
    opens com.uriel.views to javafx.fxml;
    // Abrir el paquete de tus modelos (objetos) a JavaFX base
    opens com.uriel.objetos to javafx.base, javafx.fxml, com.google.gson;
    opens com.uriel.servicios to javafx.fxml;
    exports com.uriel.servicios;
}