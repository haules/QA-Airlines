package Presentation;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class BookingEditScene {

    private static Stage dialogStage;
    private static Scene scene;
    private static Pane layout;
    private static RadioButton firstClass;
    private static RadioButton coachClass;
    private static RadioButton economyClass;
    private static Label customerLabel, addCustomerLabel;
    private static Label departure_dateLabel;
    private static Label categoryLabel;
    private static Label priceLabel;
    private static Label bookingLabel;
    private static Label routeLabel;
    private static ComboBox<String> customerBox;
    private static ComboBox<String> routeBox;
    private static VBox labelsLayout;
    private static VBox detailsLayout;
    private static ToggleGroup toggleGroup;
    private static HBox toggleBox;
    private static DatePicker departure_datePicker;
    private static Button cancelButton;
    private static Button addCustomer;
    private static Button okButton;
    private static Label priceLabelObs;
    private static HBox hBoxButtons;

    public static void initialize(){

        bookingLabel = new Label("Booking details");
        bookingLabel.relocate(190,51);
        bookingLabel.setStyle("-fx-font-size:20pt");

        customerLabel = new Label("Select customer");
        addCustomerLabel = new Label("OR");
        routeLabel = new Label("Route");
        departure_dateLabel = new Label("Departure date");
        categoryLabel = new Label("Category");
        priceLabel = new Label("Price");

        labelsLayout = new VBox();
        labelsLayout.getChildren().addAll(customerLabel,addCustomerLabel, routeLabel,departure_dateLabel,categoryLabel,priceLabel);
        labelsLayout.setSpacing(34);
        labelsLayout.relocate(41,138);

        customerBox = new ComboBox<>();
        customerBox.setMinWidth(270);

        addCustomer = new Button("New customer");
        addCustomer.setMinWidth(270);

        routeBox = new ComboBox<>();
        routeBox.setMaxWidth(270);

        departure_datePicker = new DatePicker();
        departure_datePicker.setMinWidth(270);

        firstClass = new RadioButton("First class");
        coachClass = new RadioButton("Coach class");
        economyClass = new RadioButton("Economy class");

        toggleGroup = new ToggleGroup();
        firstClass.setToggleGroup(toggleGroup);
        coachClass.setToggleGroup(toggleGroup);
        economyClass.setToggleGroup(toggleGroup);

        toggleBox = new HBox();
        toggleBox.getChildren().addAll(firstClass, coachClass, economyClass);
        toggleBox.setSpacing(10);

        priceLabelObs = new Label("");
        cancelButton = new Button("Cancel");

        okButton = new Button("OK");
        okButton.setDefaultButton(true);

        hBoxButtons = new HBox(10);
        hBoxButtons.getChildren().addAll(okButton, cancelButton);
        hBoxButtons.setAlignment(Pos.CENTER);
        detailsLayout = new VBox();
        detailsLayout.getChildren().addAll(customerBox,addCustomer, routeBox,departure_datePicker,toggleBox,priceLabelObs, hBoxButtons);
        detailsLayout.setSpacing(24);
        detailsLayout.relocate(210,139);
        toggleBox.setPadding(new Insets(10,0,0,0));
        priceLabelObs.setPadding(new Insets(10,0,0,0));

        layout = new Pane();
        layout.getChildren().addAll(bookingLabel,labelsLayout,detailsLayout);

        scene = new Scene(layout,500,600);
        scene.getStylesheets().addAll("/Presentation/style.css");

        dialogStage = new Stage();
        dialogStage.setScene(scene);
        dialogStage.initModality(Modality.APPLICATION_MODAL); //this prevents from opening multiple windows
        System.out.println("booking edit dialog initialized");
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

    public static Label getCustomerLabel() {
        return customerLabel;
    }

    public static Label getAddCustomerLabel() {
        return addCustomerLabel;
    }

    public static Label getBookingLabel() {
        return bookingLabel;
    }

    public static Label getRouteLabel() {
        return routeLabel;
    }

    public static Label getDeparture_dateLabel() {
        return departure_dateLabel;
    }

    public static Label getCategoryLabel() {
        return categoryLabel;
    }

    public static Label getPriceLabel() {
        return priceLabel;
    }

    public static VBox getLabelsLayout() {
        return labelsLayout;
    }

    public static VBox getDetailsLayout() {
        return detailsLayout;
    }

    public static ComboBox<String> getCustomerBox() {
        return customerBox;
    }

    public static ComboBox<String> getRouteBox() {
        return routeBox;
    }

    public static DatePicker getDeparture_datePicker() {
        return departure_datePicker;
    }

    public static RadioButton getFirstClass() {
        return firstClass;
    }

    public static RadioButton getCoachClass() {
        return coachClass;
    }

    public static RadioButton getEconomyClass() {
        return economyClass;
    }

    public static ToggleGroup getToggleGroup() {
        return toggleGroup;
    }

    public static HBox getToggleBox() {
        return toggleBox;
    }

    public static Button getAddCustomer() {
        return addCustomer;
    }

    public static Button getOkButton() {
        return okButton;
    }

    public static Button getCancelButton() {
        return cancelButton;
    }

    public static Label getPriceLabelObs() {
        return priceLabelObs;
    }
}

