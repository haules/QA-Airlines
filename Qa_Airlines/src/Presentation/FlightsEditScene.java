package Presentation;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class FlightsEditScene {

    private static Stage dialogStage;
    private static Scene scene;
    private static Pane layout;
    private static Label flightLabel, timeLabel, routeLabel, dateLabel, planeLabel, toLabel, priceLabel;
    private static ComboBox<String> routeComboBox, departureTime, arrivalTime;
    private static ComboBox<Integer> planeId;
    private static DatePicker departureDate;
    private static TextField priceTxt;
    private static Button okButton, cancelButton;
    private static VBox vBox1, vBox2;

    private static HBox hBoxTime,buttons;

    public static void initialize(){

        flightLabel = new Label("Flight details");
        flightLabel.relocate(190,100);
        flightLabel.setAlignment(Pos.CENTER);
        flightLabel.setStyle("-fx-font-size:20pt");

        priceLabel = new Label("Base price");
        routeLabel = new Label("Route");
        dateLabel = new Label("Date");
        timeLabel = new Label("Time");
        planeLabel = new Label ("Plane ID");

        toLabel = new Label("to");

        vBox1 = new VBox();
        vBox1.getChildren().addAll(routeLabel, dateLabel, timeLabel, planeLabel, priceLabel);
        vBox1.relocate(41,202);
        vBox1.setSpacing(34);

        routeComboBox = new ComboBox<>();
        routeComboBox.setMinWidth(248);
        departureTime = new ComboBox<>();
        arrivalTime = new ComboBox<>();
        planeId = new ComboBox<>();

        hBoxTime = new HBox(20);
        hBoxTime.getChildren().addAll(departureTime, toLabel, arrivalTime);
        priceTxt = new TextField();
        departureDate = new DatePicker();
        departureDate.setMinWidth(248);
        okButton = new Button("Ok");
        okButton.setDefaultButton(true);
        cancelButton = new Button("Cancel");
        buttons = new HBox(10);
        buttons.setAlignment(Pos.CENTER);
        buttons.getChildren().addAll(okButton, cancelButton);

        vBox2 = new VBox();
        vBox2.getChildren().addAll(routeComboBox, departureDate, hBoxTime, planeId, priceTxt, buttons);
        vBox2.setSpacing(24);
        vBox2.relocate(160,200);

        layout = new Pane();
        layout.getChildren().addAll(flightLabel, vBox1, vBox2);
        layout.getStylesheets().add("/Presentation/style.css");
        scene = new Scene(layout,500,600);
        scene.getStylesheets().addAll("/Presentation/style.css");

        dialogStage = new Stage();
        dialogStage.setScene(scene);
        dialogStage.initModality(Modality.APPLICATION_MODAL); //this prevents from opening multiple windows
        System.out.println("flight edit initialized");
    }

    public static Stage getDialogStage() {
        return dialogStage;
    }

    public static Scene getScene() {
        return scene;
    }

    public static Pane getLayout() {
        return layout;
    }

    public static Label getFlightLabel() {
        return flightLabel;
    }

    public static Label getTimeLabel() {
        return timeLabel;
    }

    public static Label getRouteLabel() {
        return routeLabel;
    }

    public static Label getDateLabel() {
        return dateLabel;
    }

    public static Label getPlaneLabel() {
        return planeLabel;
    }

    public static Label getToLabel() {
        return toLabel;
    }

    public static Label getPriceLabel() {
        return priceLabel;
    }

    public static ComboBox<String> getRouteComboBox() {
        return routeComboBox;
    }

    public static ComboBox<String> getDepartureTime() {
        return departureTime;
    }

    public static ComboBox<String> getArrivalTime() {
        return arrivalTime;
    }

    public static ComboBox<Integer> getPlaneId() {
        return planeId;
    }

    public static DatePicker getDepartureDate() {
        return departureDate;
    }

    public static TextField getPriceTxt() {
        return priceTxt;
    }

    public static Button getOkButton() {
        return okButton;
    }

    public static Button getCancelButton() {
        return cancelButton;
    }

    public static VBox getvBox1() {
        return vBox1;
    }

    public static VBox getvBox2() {
        return vBox2;
    }
}

