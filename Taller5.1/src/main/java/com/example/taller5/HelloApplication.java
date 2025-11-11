package com.example.taller5;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Main.fxml"));
        // Cargar el FXML
        Scene scene = new Scene(fxmlLoader.load());


        stage.setTitle("Taller 5 - Gestión de Datos");


        stage.setScene(scene);


        stage.setFullScreen(true);


        stage.setFullScreenExitHint("Presiona ESC para salir de pantalla completa.");


        stage.show();
    }
}