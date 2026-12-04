package org.compsci.solarpanelproject;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.io.IOException;

public class solarApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(solarApplication.class.getResource("hello-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 1024, 576);
        stage.getIcons().add(new Image(solarApplication.class.getResourceAsStream("/app_icon.png")));
        stage.setTitle("Dashboard");
        stage.setScene(scene);
        stage.show();
    }
}
