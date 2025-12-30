package org.local.fx.academy;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.local.fx.academy.util.DBConnection;

import java.io.IOException;

public class MainApp extends Application {

    private static Stage primaryStage;

    @Override
    public void start(Stage stage) throws IOException {
        primaryStage = stage;

        // Load the Main View (Dashboard)
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/org/local/fx/academy/view/MainView.fxml"));
        Parent root = loader.load();

        Scene scene = new Scene(root, 1000, 700); // Default size 1000x700

        stage.setTitle("Gestion Académique Avancée - Sprint 1");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        // 1. Test Database Connection on Startup
        System.out.println("--- Starting Application ---");
        DBConnection.getConnection();

        // 2. Launch JavaFX
        launch(args);
    }
}