package Application.Control;

import Presentation.MenuScene;
import javafx.scene.control.*;

public class MenuSceneControl {

    private static Button bookingButton, customerButton, flightButton, planeButton, exitButton;

    public static void initialize(){
        bookingButton = MenuScene.getBookingsButton();
        bookingButton.setOnAction(e -> handle_bookingsB());

        customerButton = MenuScene.getCustomersButton();
        customerButton.setOnAction(e -> handle_customersB());

        flightButton = MenuScene.getFlightsButton();
        flightButton.setOnAction(e -> handle_flightsB());

        planeButton = MenuScene.getPlanesButton();
        planeButton.setOnAction(e -> handle_planesB());

        exitButton = MenuScene.getExitButton();
        exitButton.setOnAction(e -> handle_exitsB());

    }

    public static void handle_bookingsB(){
        MainControl.showViewBookingScene();
    }

    public static void handle_customersB(){
        MainControl.showViewCustomerScene();
    }

    public static void handle_flightsB(){
        MainControl.showViewFlightsScene();
    }

    public static void handle_planesB(){
        MainControl.showViewPlanesScene();
    }

    public static void handle_exitsB(){
        MainControl.getWindow().close();
    }
}

