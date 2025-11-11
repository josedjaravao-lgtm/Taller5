package com.example.taller5.Controller;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class MainController {
    @FXML
    private BorderPane Main;

    @FXML
    protected void showFormularioProductos(ActionEvent event) {
        cargarVista ("/com/example/taller5/FormularioProducto.fxml");
    }
    @FXML
    protected void showFormulario(ActionEvent event) {
        cargarVista("/com/example/taller5/Formulario.fxml");
    }
    // Archivo: MainController.java
    @FXML
    protected void showSaleRegistration(ActionEvent event) {
        cargarVista("/com/example/taller5/VentasView.fxml");
    }

    @FXML
    protected void onSalir(ActionEvent event) {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();
        Platform.exit();
    }

    private void cargarVista(String fxmlFile) {
        try {

            java.net.URL fxmlUrl = getClass().getResource(fxmlFile);


            if (fxmlUrl == null) {

                throw new java.io.FileNotFoundException(
                        "El archivo FXML no se encontró. Revise la ruta: " + fxmlFile
                );
            }


            FXMLLoader loader = new FXMLLoader(fxmlUrl);
            javafx.scene.Node vista = loader.load();

            Main.setCenter(vista);

        } catch (java.io.FileNotFoundException e) {
            System.err.println("ERROR: El archivo FXML no existe o la ruta es incorrecta.");
            System.err.println("Ruta intentada: " + fxmlFile);
            System.err.println("Detalles: " + e.getMessage());

            e.printStackTrace();

        } catch (java.io.IOException e) {
            System.err.println("ERROR al cargar la vista FXML: " + fxmlFile);
            e.printStackTrace();
        }
    }

}
