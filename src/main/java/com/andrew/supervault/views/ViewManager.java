package com.andrew.supervault.views;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;

public class ViewManager {
    private static Scene scene;

    @FXML
    public static void init(Stage stage) throws IOException {
        Parent root = loadFXML("landing.fxml");
        scene = new Scene(root);
        stage.setScene(scene);
        stage.setTitle("Super Vault");
        stage.show();
    }

    public static void switchTo(String fxml) throws IOException {
        Parent root = loadFXML(fxml);
        scene.setRoot(root);
    }

    private static Parent loadFXML(String name) throws IOException {
        return FXMLLoader.load(Objects.requireNonNull(ViewManager.class.getResource("/com/andrew/supervault/" + name)));
    }
}
