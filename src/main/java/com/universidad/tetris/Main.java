package com.universidad.tetris;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class Main extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("game-view.fxml"));
        System.out.println(Main.class.getResource("game-view.fxml"));
        System.out.println(fxmlLoader);
        if (fxmlLoader.getLocation() == null) {
            throw new IOException("No se pudo cargar el archivo FXML: game-view.fxml");
        }
        Scene scene = new Scene(fxmlLoader.load(), 320, 240);
        stage.setTitle("Hello!");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}