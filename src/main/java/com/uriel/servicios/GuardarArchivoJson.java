package com.uriel.servicios;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.uriel.objetos.Becario;
import com.uriel.objetos.Empleado;
import com.uriel.objetos.Jefe;
import com.uriel.objetos.Jubilado;
import javafx.scene.control.Alert;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.*;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class GuardarArchivoJson {

    private final Gson gson;

    public GuardarArchivoJson() {
        // 👇 Deserializador personalizado para restaurar subclases de Empleado
        JsonDeserializer<Empleado> deserializer = (json, type, ctx) -> {
            JsonObject obj = json.getAsJsonObject();
            String tipo = obj.has("tipo") ? obj.get("tipo").getAsString() : "empleado";

            return switch (tipo.toLowerCase()) {
                case "jefe" -> ctx.deserialize(obj, Jefe.class);
                case "becario" -> ctx.deserialize(obj, Becario.class);
                case "jubilado" -> ctx.deserialize(obj, Jubilado.class);
                default -> ctx.deserialize(obj, Empleado.class);
            };
        };

        gson = new GsonBuilder()
                .registerTypeAdapter(Empleado.class, deserializer)
                .setPrettyPrinting()
                .create();
    }

    /**
     *
     * @param listaEmpleados contiene todos los empleados a guardar
     * @param stage necesita la ventana en donde se abrira el directo para guardar con filechooser
     */
    public void guardarJson(List<Empleado> listaEmpleados, Stage stage) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Archivos JSON", "*.json"));
        File file = fileChooser.showSaveDialog(stage);

        if (file != null) {
            try (FileWriter fw = new FileWriter(file)) {
                // Asegurar que cada empleado tenga el campo "tipo"
                for (Empleado e : listaEmpleados) {
                    if (e instanceof Jefe) e.setTipo("jefe");
                }

                gson.toJson(listaEmpleados, fw);
                fw.flush();

                Alert alerta = new Alert(Alert.AlertType.INFORMATION, "Archivo guardado:\n" + file.getAbsolutePath());
                alerta.setTitle("Éxito");
                alerta.show();

            } catch (IOException e) {
                Alert alerta = new Alert(Alert.AlertType.ERROR, "Error al guardar el archivo: " + e.getMessage());
                alerta.setTitle("Error");
                alerta.show();
            }
        }
    }

    /**
     * Carga empleados desde un archivo JSON
     */
    public List<Empleado> cargarJson(Stage stage) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Archivos JSON", "*.json"));
        fileChooser.setTitle("Abrir archivo de empleados");
        File file = fileChooser.showOpenDialog(stage);

        if (file != null) {
            try (FileReader reader = new FileReader(file)) {
                Type listType = new TypeToken<List<Empleado>>() {}.getType();
                List<Empleado> empleados = gson.fromJson(reader, listType);

                if (empleados != null) {
                    Alert alerta = new Alert(Alert.AlertType.INFORMATION, "Archivo cargado correctamente.\nRuta: " + file.getAbsolutePath());
                    alerta.setTitle("Carga exitosa");
                    alerta.show();
                    return empleados;
                } else {
                    Alert alerta = new Alert(Alert.AlertType.WARNING, "El archivo no contiene empleados válidos.");
                    alerta.setTitle("Archivo vacío");
                    alerta.show();
                }

            } catch (IOException e) {
                Alert alerta = new Alert(Alert.AlertType.ERROR, "Error al leer el archivo: " + e.getMessage());
                alerta.setTitle("Error de lectura");
                alerta.show();
            }
        }

        return new ArrayList<>();
    }
}
