package com.uriel.controllers;

import com.uriel.views.MenuVistaApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;

public class MenuVistaController {
    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }

    @FXML
    public void btnEjemploClick(ActionEvent actionEvent) {
        welcomeText.setText("Hola mundo!");
    }

    @FXML
    public void btnClickRegistrarEmleado(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MenuVistaApplication.class.getResource("/com/uriel/proyectofinalconinterfaz/agregar-empleado-vista.fxml"));
        Parent root = fxmlLoader.load();

        /**
         * obtiene la ventana actual(Stage) con la cual iniciamos el programa)
         */
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();

        // Crear una nueva escena con la nueva vista
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    public void btnClickMostrarInfo(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(MenuVistaApplication.class.getResource("/com/uriel/proyectofinalconinterfaz/mostra-info-vista.fxml"));
        Parent root = fxmlLoader.load();

        /**
         * obtiene la ventana actual(Stage) con la cual iniciamos el programa)
         */
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();

        // Crear una nueva escena con la nueva vista
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
}
