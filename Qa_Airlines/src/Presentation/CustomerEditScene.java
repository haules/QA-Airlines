package Presentation;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class CustomerEditScene {

    private static Stage dialogStage;
    private static Scene scene;
    private static GridPane gridPane;
    private static VBox vboxLabels, vboxTextFields;
    private static Label firstName, lastName, age, phoneNumber, passportNumber, titleLable;
    private static Button okB,cancelB;
    private static TextField firstNameT, lastNameT, ageT, phoneNumberT, passportNumberT;
    private static BorderPane borderPane;
    private static HBox hBoxButtons;

    public static void initialize() {

        titleLable = new Label();
        firstName = new Label();
        lastName = new Label();
        age = new Label();
        phoneNumber = new Label();
        passportNumber = new Label();

        firstNameT = new TextField();
        lastNameT = new TextField();
        ageT = new TextField();
        phoneNumberT = new TextField();
        passportNumberT = new TextField();

        titleLable.setText("\n\nCustomer Information");
        titleLable.setStyle("-fx-font-size:20pt");

        firstName.setText("First Name");
        lastName.setText("Last Name");
        age.setText("Age");
        phoneNumber.setText("Phone Number");
        passportNumber.setText("Passport Number");

        okB = new Button("Ok");
        okB.setDefaultButton(true);
        cancelB = new Button("Cancel");

        hBoxButtons = new HBox(10);
        hBoxButtons.getChildren().addAll(okB,cancelB);
        hBoxButtons.setAlignment(Pos.CENTER);
        gridPane = new GridPane();
        borderPane = new BorderPane();
        gridPane.setAlignment(Pos.CENTER);
        vboxLabels = new VBox();
        vboxTextFields = new VBox();
        gridPane.setHgap(10);
        vboxTextFields.setSpacing(25);
        vboxLabels.setSpacing(34);
        vboxLabels.getChildren().addAll(firstName, lastName,age, phoneNumber, passportNumber);
        vboxTextFields.getChildren().addAll(firstNameT, lastNameT,ageT, phoneNumberT, passportNumberT, hBoxButtons);
        gridPane.add(vboxLabels, 0, 0);
        gridPane.add(vboxTextFields, 1, 0);
        borderPane.setCenter(gridPane);
        borderPane.setTop(titleLable);
        borderPane.setAlignment(titleLable, Pos.CENTER);

        borderPane.getStylesheets().add("/Presentation/style.css");
        scene = new Scene(borderPane, 500, 600);
        scene.getStylesheets().addAll("/Presentation/style.css");

        dialogStage = new Stage();
        dialogStage.setScene(scene);
        dialogStage.initModality(Modality.APPLICATION_MODAL); //this prevents from opening multiple windows
        System.out.println("customer edit dialog initialized");
    }

    public static Stage getDialogStage(){
        return dialogStage;
    }

    public static Button getOkB() {
        return okB;
    }

    public static Button getCancelB() {
        return cancelB;
    }

    public static TextField getFirstNameT() {
        return firstNameT;
    }

    public static TextField getLastNameT() {
        return lastNameT;
    }

    public static TextField getAgeT() {
        return ageT;
    }

    public static TextField getPhoneNumberT() {
        return phoneNumberT;
    }

    public static TextField getPassportNumberT() {
        return passportNumberT;
    }

    public static Scene getScene() {
        return scene;
    }

    public static void setScene(Scene scene) {
        CustomerEditScene.scene = scene;
    }
}

