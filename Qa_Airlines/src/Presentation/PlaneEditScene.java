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

public class PlaneEditScene {

    private static Stage dialogStage;
    private static Scene scene;
    private static Button okButtons;
    private static Button cancelButton;
    private static GridPane gridPane;
    private static VBox vboxLabels, vboxText;
    private static Label plane_nameLabel, firstClassLabel, coachLabel, economyLabel, titleLabell;
    private static HBox buttons;
    private static TextField planeNameT, firstClassT, coachT, economyT;
    private static BorderPane borderPane;

    public static void initialize(){

        plane_nameLabel = new Label("Plane name");
        firstClassLabel = new Label("First class");
        coachLabel = new Label("Coach class");
        economyLabel = new Label("Economy class");

        planeNameT = new TextField();
        firstClassT = new TextField();
        coachT = new TextField();
        economyT = new TextField();

        titleLabell = new Label();
        titleLabell.setText("\n\nPlane details");
        titleLabell.setStyle("-fx-font-size:20pt");

        okButtons = new Button("Ok");
        okButtons.setDefaultButton(true);
        cancelButton = new Button("Cancel");

        gridPane = new GridPane();
        borderPane = new BorderPane();
        gridPane.setAlignment(Pos.CENTER);

        vboxLabels = new VBox();
        vboxText = new VBox();
        buttons = new HBox();

        buttons.setSpacing(10);
        buttons.getChildren().addAll(okButtons, cancelButton);
        buttons.setAlignment(Pos.CENTER);

        gridPane.setHgap(10);
        vboxText.setSpacing(25);
        vboxLabels.setSpacing(34);

        vboxLabels.getChildren().addAll(plane_nameLabel,firstClassLabel,coachLabel,economyLabel);
        vboxText.getChildren().addAll(planeNameT,firstClassT,coachT,economyT, buttons);
        gridPane.add(vboxLabels, 0, 0);
        gridPane.add(vboxText, 1, 0);
        borderPane.setCenter(gridPane);
        borderPane.setTop(titleLabell);
        borderPane.setAlignment(titleLabell, Pos.CENTER);

        scene = new Scene(borderPane, 500, 600);
        scene.getStylesheets().add("/Presentation/style.css");

        dialogStage = new Stage();
        dialogStage.setScene(scene);
        dialogStage.initModality(Modality.APPLICATION_MODAL); //this prevents from opening multiple windows
        System.out.println("plane edit dialog initialized");
    }

    public static Stage getDialogStage() {
        return dialogStage;
    }

    public static Button getOkButtons() {
        return okButtons;
    }

    public static Button getCancelButton() {
        return cancelButton;
    }

    public static TextField getPlaneNameT() {
        return planeNameT;
    }

    public static TextField getFirstClassT() {
        return firstClassT;
    }

    public static TextField getCoachT() {
        return coachT;
    }

    public static TextField getEconomyT() {
        return economyT;
    }

    public static BorderPane getBorderPane() {
        return borderPane;
    }

    public static HBox getButtons() {
        return buttons;
    }

    public static Scene getScene() {
        return scene;
    }
}


