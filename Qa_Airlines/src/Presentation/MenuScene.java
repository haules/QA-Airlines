package Presentation;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;

public class MenuScene {

    private static Scene scene;
    private static Pane layoutPane;
    private static VBox vBox;
    private static Label quoteLbl, welcomeLbl;
    private static ImageView image;
    private static Button bookingsButton, customersButton, flightsButton, planesButton, exitButton;

    public static void initialize() {

        quoteLbl = new Label("\"We humans have become like the birds in the sky,\n " +
                "\tthe only difference is that we have attached 2 engines to our wings\"");
        quoteLbl.setId("quote");
        quoteLbl.relocate(49,519);

        welcomeLbl = new Label("   Welcome!\n  QA-Airlines");
        welcomeLbl.setId("welcome");
        welcomeLbl.setAlignment(Pos.CENTER);
        welcomeLbl.relocate(809,89);

        image = new ImageView("/Presentation/img.jpg");
        image.setFitHeight(379);
        image.setFitWidth(679);
        image.relocate(29,84);

        bookingsButton = new Button("Bookings");
        bookingsButton.setAlignment(Pos.CENTER);
        bookingsButton.getStyleClass().add("menu-button");

        customersButton = new Button("Customers");
        customersButton.setAlignment(Pos.CENTER);
        customersButton.getStyleClass().add("menu-button");

        flightsButton = new Button("Flights");
        flightsButton.setAlignment(Pos.CENTER);
        flightsButton.getStyleClass().add("menu-button");

        planesButton = new Button("Planes");
        planesButton.setAlignment(Pos.CENTER);
        planesButton.getStyleClass().add("menu-button");

        exitButton = new Button("Exit");
        exitButton.setId("exit-button");
        exitButton.setAlignment(Pos.CENTER);

        vBox = new VBox(10);
        vBox.setAlignment(Pos.TOP_CENTER);
        vBox.relocate(939,319);
        vBox.getChildren().addAll(bookingsButton, customersButton, flightsButton, planesButton, exitButton);
        layoutPane = new Pane();
        layoutPane.getChildren().addAll(quoteLbl, image, welcomeLbl, vBox);
        scene = new Scene(layoutPane, 1200, 700);
        scene.getStylesheets().add("Presentation/style.css");

        System.out.println("menu initialized");
    }

    public static Scene getScene() {
        return scene;
    }

    public static Pane getLayoutPane() {
        return layoutPane;
    }

    public static VBox getvBox() {
        return vBox;
    }

    public static Label getQuoteLbl() {
        return quoteLbl;
    }

    public static Label getWelcomeLbl() {
        return welcomeLbl;
    }

    public static ImageView getImage() {
        return image;
    }

    public static Button getBookingsButton() {
        return bookingsButton;
    }

    public static Button getCustomersButton() {
        return customersButton;
    }

    public static Button getFlightsButton() {
        return flightsButton;
    }

    public static Button getPlanesButton() {
        return planesButton;
    }

    public static Button getExitButton() {
        return exitButton;
    }
}

