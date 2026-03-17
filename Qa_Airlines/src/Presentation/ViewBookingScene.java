package Presentation;

import Application.DataTypes.BookingTable;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;

public class ViewBookingScene {

    private static TableView<BookingTable> table;
    private static TableColumn<BookingTable, String> dateColumn;
    private static TableColumn<BookingTable, String> nameColumn;
    private static TableColumn<BookingTable, String> routeColumn;
    private static Label flightLabel;
    private static Label categoryObs;
    private static Label priceLabel;
    private static Label priceObs;
    private static Label departureDateLabel;
    private static Label categoryLabel;
    private static Label departureDateObs;
    private static Label arrivalDateLabel;
    private static Label arrivalDateObs;
    private static VBox flightDetails;
    private static VBox flightDetailsObs;

    private static Scene scene;
    private static Pane layout;

    private static VBox customerDetailsVertical;
    private static VBox customerDetailsVerticalObs;
    private static Label customerDetailsLabel;
    private static Label firstNameLabel;
    private static Label firstNameObs;
    private static Label passportLabel;
    private static Label passportObs;
    private static Label phoneNumberLabel;
    private static Label phoneNumberObs;
    private static Label lastNameLabel;
    private static Label lastNameObs;
    private static Label ageLabel;
    private static Label ageObs;

    private static Button addBookingButton;
    private static Button cancelButton;
    private static Button backButton;
    private static Button editButton;
    private static TextField searchBar;
    private static HBox buttonLayout;

    public static void initialize(){

        dateColumn=new TableColumn<>("Departure date");
        dateColumn.setCellValueFactory(cellData -> cellData.getValue().departureDateProperty());
        nameColumn=new TableColumn<>("Customer name");
        nameColumn.setCellValueFactory(cellData -> cellData.getValue().customerProperty());
        routeColumn=new TableColumn<>("\t\t\tRoute");
        routeColumn.setMinWidth(160);
        routeColumn.setCellValueFactory(cellData -> cellData.getValue().routeProperty());

        table=new TableView<>();
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        table.getColumns().addAll(dateColumn, routeColumn, nameColumn);
        table.relocate(32,34);
        table.setMinWidth(610);
        table.setMinHeight(580);

        flightLabel=new Label("Flight Details");
        flightLabel.getStyleClass().add("label-simple");
        flightLabel.setStyle("-fx-font-size: 20pt");
        flightLabel.relocate(700, 40);

        departureDateLabel = new Label("Departure");
        departureDateLabel.getStyleClass().add("label-simple");
        departureDateObs = new Label("");

        arrivalDateLabel = new Label("Arrival");
        arrivalDateLabel.getStyleClass().add("label-simple");
        arrivalDateObs = new Label("");

        categoryLabel = new Label("Category");
        categoryLabel.getStyleClass().add("label-simple");
        categoryObs = new Label("");

        priceLabel = new Label("Price");
        priceLabel.getStyleClass().add("label-simple");
        priceObs = new Label("");

        flightDetails = new VBox();
        flightDetails.getChildren().addAll(departureDateLabel, arrivalDateLabel,categoryLabel,priceLabel);
        flightDetails.relocate(700,100);
        flightDetails.setSpacing(25);

        flightDetailsObs = new VBox();
        flightDetailsObs.getChildren().addAll(departureDateObs, arrivalDateObs,categoryObs,priceObs);
        flightDetailsObs.relocate(900,100);
        flightDetailsObs.setSpacing(25);

        customerDetailsLabel =new Label("Customer Details");
        customerDetailsLabel.getStyleClass().add("label-simple");
        customerDetailsLabel.setStyle("-fx-font-size:20pt");
        customerDetailsLabel.relocate(700,310);

        firstNameLabel = new Label("First Name");
        firstNameLabel.getStyleClass().add("label-simple");
        firstNameObs = new Label("");

        lastNameLabel = new Label("Last name");
        lastNameLabel.getStyleClass().add("label-simple");
        lastNameObs =new Label("");

        ageLabel=new Label("Age");
        ageLabel.getStyleClass().add("label-simple");
        ageObs = new Label("");

        passportLabel=new Label("Passport");
        passportLabel.getStyleClass().add("label-simple");
        passportObs=new Label("");

        phoneNumberLabel =new Label("Phone number");
        phoneNumberLabel.getStyleClass().add("label-simple");
        phoneNumberObs =new Label("");

        customerDetailsVertical = new VBox();
        customerDetailsVertical.getChildren().addAll(firstNameLabel, lastNameLabel,ageLabel,passportLabel, phoneNumberLabel);
        customerDetailsVertical.relocate(700,370);
        customerDetailsVertical.setSpacing(25);
        customerDetailsVerticalObs =new VBox();
        customerDetailsVerticalObs.getChildren().addAll(firstNameObs, lastNameObs,ageObs,passportObs, phoneNumberObs);
        customerDetailsVerticalObs.relocate(900,370);
        customerDetailsVerticalObs.setSpacing(25);

        searchBar =new TextField();
        searchBar.setPromptText("search");
        searchBar.relocate(32,642);
        searchBar.setMinWidth(605);

        backButton=new Button("Back");
        addBookingButton =new Button("Add..");
        editButton=new Button("Edit..");
        cancelButton=new Button("Remove");

        buttonLayout=new HBox();
        buttonLayout.getChildren().addAll(addBookingButton,editButton,cancelButton,backButton);
        buttonLayout.relocate(720,642);
        buttonLayout.setSpacing(20);

        layout=new Pane();
        layout.getChildren().addAll(table, flightDetails, flightDetailsObs, customerDetailsLabel, customerDetailsVertical, customerDetailsVerticalObs,flightLabel,buttonLayout, searchBar);
        scene = new Scene(layout,1200,700);
        scene.getStylesheets().add("/Presentation/style.css");

        System.out.println("bookings scene initialized");
    }

    public static Scene getScene() {
        return scene;
    }

    public static Pane getLayout() {
        return layout;
    }

    public static TableView<BookingTable> getTable() {
        return table;
    }

    public static TableColumn<BookingTable, String> getDateColumn() {
        return dateColumn;
    }

    public static TableColumn<BookingTable, String> getNameColumn() {
        return nameColumn;
    }

    public static TableColumn<BookingTable, String> getRouteColumn() {
        return routeColumn;
    }

    public static Label getFlightLabel() {
        return flightLabel;
    }

    public static Label getDepartureDateLabel() {
        return departureDateLabel;
    }

    public static Label getDepartureDateObs() {
        return departureDateObs;
    }

    public static Label getArrivalDateLabel() {
        return arrivalDateLabel;
    }

    public static Label getArrivalDateObs() {
        return arrivalDateObs;
    }

    public static Label getCategoryLabel() {
        return categoryLabel;
    }

    public static Label getCategoryObs() {
        return categoryObs;
    }

    public static Label getPriceLabel() {
        return priceLabel;
    }

    public static Label getPriceObs() {
        return priceObs;
    }

    public static VBox getFlightDetails() {
        return flightDetails;
    }

    public static VBox getFlightDetailsObs() {
        return flightDetailsObs;
    }

    public static Label getCustomerDetailsLabel() {
        return customerDetailsLabel;
    }

    public static Label getFirstNameLabel() {
        return firstNameLabel;
    }

    public static Label getFirstNameObs() {
        return firstNameObs;
    }

    public static Label getLastNameLabel() {
        return lastNameLabel;
    }

    public static Label getLastNameObs() {
        return lastNameObs;
    }

    public static Label getAgeLabel() {
        return ageLabel;
    }

    public static Label getAgeObs() {
        return ageObs;
    }

    public static Label getPassportLabel() {
        return passportLabel;
    }

    public static Label getPassportObs() {
        return passportObs;
    }

    public static Label getPhoneNumberLabel() {
        return phoneNumberLabel;
    }

    public static Label getPhoneNumberObs() {
        return phoneNumberObs;
    }

    public static VBox getCustomerDetailsVertical() {
        return customerDetailsVertical;
    }

    public static VBox getCustomerDetailsVerticalObs() {
        return customerDetailsVerticalObs;
    }

    public static TextField getSearchBar() {
        return searchBar;
    }

    public static Button getAddBookingButton() {
        return addBookingButton;
    }

    public static Button getCancelButton() {
        return cancelButton;
    }

    public static Button getBackButton() {
        return backButton;
    }

    public static Button getEditButton() {
        return editButton;
    }

    public static HBox getButtonLayout() {
        return buttonLayout;
    }
}

