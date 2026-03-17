package Presentation;

import Application.Control.*;
import DataAccess.DataConnection;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application{

    public static void main(String[] args) {
        launch(args);
    }

    public void start(Stage primaryStage)throws Exception {
        MainControl.showLoginScene();
    }
}

