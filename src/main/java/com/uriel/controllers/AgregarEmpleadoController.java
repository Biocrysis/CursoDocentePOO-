package com.uriel.controllers;

import com.uriel.objetos.Empleado;
import com.uriel.objetos.Jefe;
import com.uriel.servicios.GuardarArchivoJson;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.CheckBox;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class AgregarEmpleadoController {
    @FXML
    public CheckBox chkSiTarde;
    @FXML
    public TextField inputNombreGuardar;
    @FXML
    public TextField inputSalarioBaseGuardar;
    @FXML
    public TextField inputDescuentoTotalGuardar;
    @FXML
    public TextField inputBonoTotalGuardar;
    @FXML
    public TextField inputHorasGuardar;

    public static List<Empleado> getListaDeEmpleados() {
        return listaDeEmpleados;
    }

    public static void setListaDeEmpleados(List<Empleado> listaDeEmpleados) {
        AgregarEmpleadoController.listaDeEmpleados = listaDeEmpleados;
    }

    //  variable global para evitar que la lista se reinicie
    public static List<Empleado> listaDeEmpleados = new ArrayList<>();


    public void btnClickRegresarMenuPrincipal(ActionEvent actionEvent) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(
                getClass().getResource("/com/uriel/proyectofinalconinterfaz/menu-vista.fxml")
        );
        Parent root = fxmlLoader.load();

        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    public void clickGuardarEmpleado(ActionEvent actionEvent) {

        Empleado empleado = new Jefe();
        empleado.setNombre(inputNombreGuardar.getText());
        empleado.setSalarioBase(Double.parseDouble(inputSalarioBaseGuardar.getText()));
        empleado.setDescuentoTotal(Double.parseDouble(inputDescuentoTotalGuardar.getText()));
        empleado.setBonoTotal(Double.parseDouble(inputBonoTotalGuardar.getText()));
        empleado.setHorasTrabajadas(Integer.parseInt(inputHorasGuardar.getText()));
        empleado.setLlegoTarde(chkSiTarde.isSelected());
        listaDeEmpleados.add(empleado);

        for (Empleado empleado1 : listaDeEmpleados) {
            System.out.println(empleado1);
        }


    }

    @FXML
    public void clickGuardarTodosLosEmpleados(ActionEvent actionEvent) {
        Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        GuardarArchivoJson guardarArchivoJson = new GuardarArchivoJson();
        guardarArchivoJson.guardarJson(listaDeEmpleados, stage);

    }
}
