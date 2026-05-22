package org.example;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class Main extends Application {
    @Override
    public void start(Stage primaryStage) {
        //Se crea el gridPane
        GridPane grid = new GridPane();
        grid.setPadding(new Insets(20));
        grid.setVgap(15);
        grid.setHgap(10);
//Se crean las cosas necesarias para el formulario
        TextField campoTexto = new TextField();
        Button botonValidar = new Button("Validar");
        Label mensajeError = new Label();
        //Se pone en la posicion correcta en el gridpane
        grid.add(new Label("Usuario:"), 0, 0);
        grid.add(campoTexto, 1, 0);
        grid.add(botonValidar, 1, 1);
        grid.add(mensajeError, 1, 2);
//Se comprueba con el boton que todos los campos esten completos
        botonValidar.setOnAction(event -> {
            if (campoTexto.getText().trim().isEmpty()) {
                mensajeError.setText("Error: El campo no puede estar vacío.");
                mensajeError.setTextFill(Color.RED);
            } else {
                mensajeError.setText("Datos correctos.");
                mensajeError.setTextFill(Color.GREEN);
            }
        });

        Scene scene = new Scene(grid, 400, 200);
        primaryStage.setTitle("Ejercicio 16 - Validación de Formulario");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}