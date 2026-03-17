package Application.Control;

import Application.DataTypes.*;
import DataAccess.*;
import Presentation.ViewBookingScene;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.*;

import java.time.LocalDate;
import java.util.Optional;

public class ViewBookingSceneControl {

    private static TableView<BookingTable> tableView;
    private static Label departureDateObs;
    private static Label arrivalDateObs;
    private static Label classCategoryObs;
    private static Label basePriceObs;

    private static TextField searchBar;
    private static Button addBookingButton;
    private static Button cancelButton;
    private static Button backButton;
    private static Button editButton;

    private static Label firstNameObs;
    private static Label lastNameObs;
    private static Label passportObs;
    private static Label phoneNumberObs;
    private static Label ageObs;

    private static ObservableList<BookingTable> bookingTables, tableItems;
    private static double refund;

    public static void initialize() {

        tableView = ViewBookingScene.getTable();
        tableView.setItems(BookingTableData.getBookingTableItems());
        tableView.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> displayBookingInfo(newValue));

        departureDateObs = ViewBookingScene.getDepartureDateObs();
        arrivalDateObs = ViewBookingScene.getArrivalDateObs();
        classCategoryObs = ViewBookingScene.getCategoryObs();
        basePriceObs = ViewBookingScene.getPriceObs();

        firstNameObs = ViewBookingScene.getFirstNameObs();
        lastNameObs = ViewBookingScene.getLastNameObs();
        ageObs = ViewBookingScene.getAgeObs();
        passportObs = ViewBookingScene.getPassportObs();
        phoneNumberObs = ViewBookingScene.getPhoneNumberObs();

        addBookingButton = ViewBookingScene.getAddBookingButton();
        addBookingButton.setOnAction(e -> handle_addButton());

        cancelButton = ViewBookingScene.getCancelButton();
        cancelButton.setOnAction(e -> handle_cancelButton());

        backButton = ViewBookingScene.getBackButton();
        backButton.setOnAction(e -> handle_backButton());

        editButton = ViewBookingScene.getEditButton();
        editButton.setOnAction(e -> handle_editButton());

        searchBar = ViewBookingScene.getSearchBar();
        bookingTables = tableView.getItems();
        initializeSearch();
    }

    public static void handle_backButton() {
        MainControl.showMenuScene();
    }

    public static void handle_addButton(){
        BookingTable bookingTable = new BookingTable();
        Booking booking = new Booking();
        boolean okPressed = MainControl.showBookingEditScene(bookingTable, booking);

        if (okPressed) {
            booking = BookingEditSceneControl.getBookings();
            BookingData.insertBooking(booking); //add booking to database
            tableView.setItems(BookingTableData.getBookingTableItems()); //set the table items
            bookingTables = tableView.getItems();

            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.initOwner(MainControl.getWindow());
            alert.setContentText("Booking is added!");
            alert.showAndWait();

            System.out.println("New booking is added");
        }
    }

    public static void handle_editButton(){
        BookingTable bookingTable = tableView.getSelectionModel().getSelectedItem();
        Booking booking = new Booking();

        if(bookingTable != null) {
            for(Flight flight: FlightData.getFlight()){
                if(booking.getFlightId()==flight.getFlightId())
                    if(booking.getFareClass().equalsIgnoreCase("Category - First Class"))
                        flight.setFirstClassLeft(flight.getFirstClassLeft() + 1);
                    else if(booking.getFareClass().equalsIgnoreCase("Category - Coach"))
                        flight.setCoachLeft(flight.getCoachLeft() + 1);
                    else flight.setEconomyLeft(flight.getEconomyLeft() + 1);
                FlightData.updateFlight(flight);
                break;
            }
            boolean okPressed = MainControl.showBookingEditScene(bookingTable, booking);
            if (okPressed) {
                booking = BookingEditSceneControl.getBookings();
                BookingData.updateBooking(booking);
                tableView.setItems(BookingTableData.getBookingTableItems());
                tableView.getSelectionModel().select(bookingTable);
                bookingTables = tableView.getItems();
                Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
                alert.initOwner(MainControl.getWindow());
                alert.setContentText("Booking is edited!");
                alert.showAndWait();
                System.out.println("Booking edited");
            }
        } else {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.initOwner(MainControl.getWindow());
            alert.setHeaderText("Select a booking!");
            alert.setContentText("No booking is selected!");
            alert.showAndWait();
        }
    }

    public static void handle_cancelButton() {
        BookingTable bookingTable = tableView.getSelectionModel().getSelectedItem();
        Booking booking = new Booking();
        if (bookingTable != null) {
            refund = 0.0;
            for (Booking booking1 : BookingData.getBookings())
                if (bookingTable.getBookingId() == booking1.getBookingId()) {
                    booking = booking1;
                    break;
                }
            if (LocalDate.parse(bookingTable.getDepartureDate()).isBefore(LocalDate.now().plusDays(2))) {
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.initOwner(MainControl.getWindow());
                alert.setHeaderText("Cancelling is not possible");
                alert.setContentText("Departure is less than 2 days, cancelling the booking is not possible");
                alert.showAndWait();
            }else {
                for (Flight flight : FlightData.getFlight())
                    if (flight.getFlightId() == booking.getFlightId()) {
                        if (booking.getFareClass().equalsIgnoreCase("Category - First class"))
                            refund = flight.getPrice() + flight.getPrice() * 1/2;
                        else if (booking.getFareClass().equalsIgnoreCase("Category - Coach"))
                            refund = (flight.getPrice() + flight.getPrice() * 1/4) * 85/100;
                        else if (LocalDate.parse(bookingTable.getDepartureDate()).isBefore(LocalDate.now().plusWeeks(2)))
                            refund = 0;
                        else
                            refund = flight.getPrice() * 70/100;
                        break;
                    }
                cancelBooking(bookingTable,booking);
            }
        }else {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.initOwner(MainControl.getWindow());
            alert.setHeaderText("Select a booking!");
            alert.setContentText("No booking is selected!");
            alert.showAndWait();
        }
    }

    public static void cancelBooking(BookingTable bookingTable, Booking booking) {

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.initOwner(MainControl.getWindow());
        alert.setHeaderText("Remove booking");
        alert.setContentText("Are you sure you want to cancel " + bookingTable.getCustomer() + "'s booking?" +
                "\nThe refund will be " + refund + " coins.");
        Optional<ButtonType> result = alert.showAndWait();
        if (result.get() == ButtonType.OK) {

            BookingData.deleteBooking(booking);

            tableView.setItems(BookingTableData.getBookingTableItems());
            bookingTables = tableView.getItems();

            Alert alert1 = new Alert(Alert.AlertType.CONFIRMATION);
            alert1.initOwner(MainControl.getWindow());
            alert1.setContentText("Booking is canceled!\n"
                    + bookingTable.getCustomer() + " was refunded " + refund + " coins.");
            alert1.showAndWait();

            for (Flight flight : FlightData.getFlight())
                if (flight.getFlightId() == booking.getFlightId()) {
                    if (booking.getFareClass().equalsIgnoreCase("Category - First class"))
                        flight.setFirstClassLeft(flight.getFirstClassLeft() + 1);
                    else if (booking.getFareClass().equalsIgnoreCase("Category - Coach"))
                        flight.setCoachLeft(flight.getCoachLeft() + 1);
                    else
                        flight.setEconomyLeft(flight.getEconomyLeft() + 1);
                }

            System.out.println("Booking removed");
        }else {
            alert.close();
        }
    }

    public static void displayBookingInfo(BookingTable bookingTable) {
        if(bookingTable != null) {
            Booking booking = new Booking();
            for(Booking b : BookingData.getBookings())
                if(b.getBookingId() == bookingTable.getBookingId()) {
                    booking = b;
                    break;
                }
            FlightTable flight = new FlightTable();
            for(FlightTable flightTable : FlightTableData.getFlightTableItems())
                if(flightTable.getFlightId() == booking.getFlightId()) {
                    flight = flightTable;
                    break;
                }
            Customer customer = new Customer();
            for(Customer cust : CustomerData.getCustomers())
                if(cust.getCustomerId() == booking.getCustomerId()) {
                    customer = cust;
                    break;
                }
            departureDateObs.setText(flight.getDepartureDate() + ", " + flight.getDepartureCity());
            arrivalDateObs.setText(flight.getDepartureDate() + ", " + flight.getArrivalCity());
            classCategoryObs.setText(booking.getFareClass());

            if(booking.getFareClass().equalsIgnoreCase("first class"))
                basePriceObs.setText(String.valueOf(flight.getPrice()+flight.getPrice()*1/2) + " coins.");
            else if(booking.getFareClass().equalsIgnoreCase("coach"))
                basePriceObs.setText(String.valueOf((flight.getPrice()+flight.getPrice()*1/4) + " coins."));
            else
                basePriceObs.setText(String.valueOf(flight.getPrice() + " coins."));

            firstNameObs.setText(customer.getFirstName());
            lastNameObs.setText(customer.getLastName());
            ageObs.setText(String.valueOf(customer.getAge()));
            passportObs.setText(customer.getPassportNumber());
            phoneNumberObs.setText(customer.getPhoneNr());
        }else {
            departureDateObs.setText("");
            arrivalDateObs.setText("");
            classCategoryObs.setText("");
            basePriceObs.setText("");
            firstNameObs.setText("");
            lastNameObs.setText("");
            ageObs.setText("");
            passportObs.setText("");
            phoneNumberObs.setText("");
        }
    }
    public static void initializeSearch(){
        searchBar.textProperty().addListener(observable -> {
            if (searchBar.textProperty().get().isEmpty()) {
                tableView.setItems(bookingTables);
                return;
            }
            tableItems = FXCollections.observableArrayList();
            for(BookingTable b : bookingTables){
                if(b.getRoute().toUpperCase().contains(searchBar.getText().toUpperCase()) ||
                        b.getCustomer().toUpperCase().contains(searchBar.getText().toUpperCase())) {
                    tableItems.add(b);
                }
            }
            tableView.setItems(tableItems);
        });
    }
}

