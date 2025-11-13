package com.uriel.controllers;

import com.uriel.objetos.Empleado;
import com.uriel.servicios.GuardarArchivoJson;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class MostrarInformacionController {
    @FXML
    public TableColumn<Empleado,String> colNombre;
    @FXML
    private TableView<Empleado> tablaMostrarEmpleado;



    @FXML
    public void btnClickRegresarMenuPrincipal(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/com/uriel/proyectofinalconinterfaz/menu-vista.fxml")
        );
        Parent root = fxmlLoader.load();

        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
    @FXML
    public void initialize(){
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
    }

    public void btnClickMostrarTodo(ActionEvent actionEvent) {
        List<Empleado> listaDeEmpleados = AgregarEmpleadoController.getListaDeEmpleados();
        ObservableList<Empleado> empleadoObservableList = FXCollections.observableArrayList(listaDeEmpleados);
        tablaMostrarEmpleado.setItems(empleadoObservableList);
    }

    @FXML
    public void btnClickCargar(ActionEvent actionEvent) {
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        GuardarArchivoJson  guardarArchivoJson = new GuardarArchivoJson();
        List<Empleado> listaCargadaDeEmpleado = (List<Empleado>) guardarArchivoJson.cargarJson( stage);
        AgregarEmpleadoController.setListaDeEmpleados(listaCargadaDeEmpleado);
    }
}
