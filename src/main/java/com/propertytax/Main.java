package com.propertytax;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {
    private static final int INITIAL_WIDTH = 760;
    private static final int INITIAL_HEIGHT = 620;

    @Override
    public void start(Stage primaryStage) throws Exception {
        Parent root = FXMLLoader.load(
                getClass().getResource("/com/propertytax/property-tax-view.fxml"));

        Scene scene = new Scene(root, INITIAL_WIDTH, INITIAL_HEIGHT);
        scene.getStylesheets().add(
                getClass().getResource("/com/propertytax/styles.css").toExternalForm());

        primaryStage.setTitle("Property Tax Calculator");
        primaryStage.setScene(scene);
        primaryStage.setMinWidth(640);
        primaryStage.setMinHeight(540);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
