package Application.Control;

import Application.DataTypes.*;
import DataAccess.*;
import Presentation.BookingEditScene;
import javafx.scene.control.*;
import javafx.util.Callback;
import java.time.LocalDate;
import java.util.ArrayList;

public class BookingEditSceneControl {

    private static DatePicker departureDatePicker;
    private static Booking bookings;
    private static BookingTable bookingTable;

    private static Button addCustomer;
    private static Button okButton;
    private static Button cancelButton;

    private static RadioButton firstClass;
    private static RadioButton coachClass;
    private static RadioButton economyClass;

    private static boolean okPressed = false;

    private static ComboBox<String> customerComboBox;
    private static ComboBox<String> routeComboBox;

    private static Label priceLabelObs;


    public static void initialize() {
        customerComboBox = BookingEditScene.getCustomerBox();
        for(Customer customer : CustomerData.getCustomers())
            if(!customerComboBox.getItems().contains(customer.getFirstName() + " " + customer.getLastName()))
                customerComboBox.getItems().add(customer.getFirstName() + " " + customer.getLastName());

        routeComboBox = BookingEditScene.getRouteBox();
        routeComboBox.setOnAction(e -> setDatePicker());

        for(Airline airline : AirlineData.getAirlines())
            if(!routeComboBox.getItems().contains(airline.getDepartureCity() + " -> " + airline.getArrivalCity()))
                routeComboBox.getItems().add(airline.getDepartureCity() + " -> " + airline.getArrivalCity());

        departureDatePicker = BookingEditScene.getDeparture_datePicker();
        departureDatePicker.setOnAction(e-> setAvailableSeat());

        firstClass = BookingEditScene.getFirstClass();
        firstClass.setOnAction(e -> setPrice());
        coachClass = BookingEditScene.getCoachClass();
        coachClass.setOnAction(e -> setPrice());
        economyClass = BookingEditScene.getEconomyClass();
        economyClass.setOnAction(e -> setPrice());

        addCustomer = BookingEditScene.getAddCustomer();
        addCustomer.setOnAction(e -> {
            ViewCustomerSceneControl.handle_addB();
            Customer customer = CustomerEditSceneControl.getCustomer();
            customerComboBox.getItems().add(customer.getFirstName() + " " + customer.getLastName());
            customerComboBox.setValue(customer.getFirstName() + " " + customer.getLastName());
        });

        priceLabelObs = BookingEditScene.getPriceLabelObs();

        cancelButton = BookingEditScene.getCancelButton();
        cancelButton.setOnAction(e -> handleClose());

        okButton = BookingEditScene.getOkButton();
        okButton.setOnAction(e -> handle_okButton());
    }

    public static void setAvailableSeat() {
        try{
            String flight_route = routeComboBox.getValue();
            String flight_date = departureDatePicker.getValue().toString();

            for (FlightTable flightTable : FlightTableData.getFlightTableItems()) {
                if (flightTable.getDepartureDate().equalsIgnoreCase(flight_date) &&
                        (flightTable.getDepartureCity() + " -> "
                                + flightTable.getArrivalCity()).equalsIgnoreCase(flight_route)) {

                    for(Flight flight: FlightData.getFlight())
                        if(flight.getFlightId()==flightTable.getFlightId()){
                            if(flight.getEconomyLeft() < 1) {
                                economyClass.setDisable(true);
                                economyClass.setSelected(false);
                            }else {
                                economyClass.setDisable(false);
                                economyClass.setSelected(true);
                            }
                            if(flight.getCoachLeft() < 1) {
                                coachClass.setDisable(true);
                                coachClass.setSelected(false);
                            }else {
                                coachClass.setDisable(false);
                            }
                            if(flight.getFirstClassLeft() < 1) {
                                firstClass.setDisable(true);
                                firstClass.setSelected(false);
                            }else {
                                firstClass.setDisable(false);
                            }
                            break;
                        }

                    if (firstClass.isSelected())
                        priceLabelObs.setText(String.valueOf(flightTable.getPrice() + flightTable.getPrice() * 1 / 2) + " coins.");
                    else
                    if (coachClass.isSelected())
                        priceLabelObs.setText(String.valueOf(flightTable.getPrice() + flightTable.getPrice() * 1 / 4) + " coins.");
                    else priceLabelObs.setText(String.valueOf(flightTable.getPrice()) + " coins");
                    break;
                }
            }
        } catch(Exception e){
            e.printStackTrace();
        }
    }

    public static void setPrice() {
        try{
            String flight_route = routeComboBox.getValue();
            String flight_date = departureDatePicker.getValue().toString();

            for (FlightTable flightTable : FlightTableData.getFlightTableItems())
                if (flightTable.getDepartureDate().equalsIgnoreCase(flight_date) &&
                        (flightTable.getDepartureCity() + " -> " + flightTable.getArrivalCity()).equalsIgnoreCase(flight_route)) {

                    if (firstClass.isSelected())
                        priceLabelObs.setText(String.valueOf(flightTable.getPrice() + flightTable.getPrice() * 1 / 2) + " coins.");
                    else
                    if (coachClass.isSelected())
                        priceLabelObs.setText(String.valueOf(flightTable.getPrice() + flightTable.getPrice() * 1 / 4) + " coins.");

                    else priceLabelObs.setText(String.valueOf(flightTable.getPrice()) + " coins");
                    break;
                }
        } catch(Exception e){
            e.printStackTrace();
        }
    }

    public static void setBooking(BookingTable bookingTable, Booking booking1) {
        BookingEditSceneControl.bookingTable = bookingTable;
        bookings = booking1;
        boolean existing = false;

        for(Booking booking : BookingData.getBookings())
            if(BookingEditSceneControl.bookingTable.getBookingId() == booking.getBookingId()) {
                bookings = booking;
                existing = true;
                break;
            }
        if(existing) {
            Customer customer = new Customer();
            for (Customer customer1 : CustomerData.getCustomers())
                if (bookings.getCustomerId() == customer1.getCustomerId()) {
                    customer = customer1;
                    break;
                }

            FlightTable flight = new FlightTable();
            for (FlightTable flightTable : FlightTableData.getFlightTableItems()) {
                if(bookings.getFlightId() == flightTable.getFlightId()) {
                    flight = flightTable;
                    break;
                }
            }

            customerComboBox.setValue(customer.getFirstName() + " " + customer.getLastName());
            routeComboBox.setValue(flight.getDepartureCity() + " -> " + flight.getArrivalCity());
            setDatePicker();
            departureDatePicker.setValue(LocalDate.parse(flight.getDepartureDate()));
            if(bookings.getFareClass().equalsIgnoreCase("first class"))
                firstClass.setSelected(true);
            else if(bookings.getFareClass().equalsIgnoreCase("coach"))
                coachClass.setSelected(true);
            else economyClass.setSelected(true);
            setPrice();
        }
    }

    public static void handle_okButton() {
        if(isInputValid()) {
            String customer = customerComboBox.getValue();
            for (Customer c : CustomerData.getCustomers()) {
                if ((c.getFirstName() + " " + c.getLastName()).equalsIgnoreCase(customer)) {
                    bookings.setCustomerId(c.getCustomerId());
                    break;
                }
            }
            String flightRoute = routeComboBox.getValue();
            String flightDate = departureDatePicker.getValue().toString();
            for (FlightTable flightTable : FlightTableData.getFlightTableItems()) {
                if (flightTable.getDepartureDate().equalsIgnoreCase(flightDate) &&
                        (flightTable.getDepartureCity() + " -> " + flightTable.getArrivalCity()).equalsIgnoreCase(flightRoute)) {
                    bookings.setFlightId(flightTable.getFlightId());
                    break;
                }
            }
            if (firstClass.isSelected())
                bookings.setFareClass("First class");
            else if (coachClass.isSelected())
                bookings.setFareClass("Coach");
            else bookings.setFareClass("Economy");

            for (Flight flight : FlightData.getFlight()) {
                if (flight.getFlightId() == bookings.getFlightId()) {
                    if (bookings.getFareClass().equalsIgnoreCase("first class"))
                        flight.setFirstClassLeft(flight.getFirstClassLeft() - 1);
                    else if (bookings.getFareClass().equalsIgnoreCase("coach"))
                        flight.setCoachLeft(flight.getCoachLeft() - 1);
                    else flight.setEconomyLeft(flight.getEconomyLeft() - 1);
                    FlightData.updateFlight(flight);
                    break;
                }
            }
            okPressed = true;
            BookingEditScene.getDialogStage().close();
        }
    }

    public static void handleClose(){
        okPressed = false;
        BookingEditScene.getDialogStage().close();
    }

    public static void setDatePicker() {
        ArrayList<String> flightDates = new ArrayList<>();
        if(!routeComboBox.getSelectionModel().isEmpty())
            try {
                for (FlightTable flightTable : FlightTableData.getFlightTableItems()) {
                    if(routeComboBox.getValue().equalsIgnoreCase(flightTable.getDepartureCity()
                            + " -> " + flightTable.getArrivalCity()) &&
                            LocalDate.parse(flightTable.getDepartureDate()).isAfter(LocalDate.now()) &&
                            flightAvailable(flightTable))
                        flightDates.add(flightTable.getDepartureDate());
                }
                if (flightDates.isEmpty()) {
                    Alert alert = new Alert(Alert.AlertType.INFORMATION);
                    alert.initOwner(MainControl.getWindow());
                    alert.setHeaderText("No flights are available");
                    alert.setContentText("This route has no flights available");
                    alert.showAndWait();
                }
                final Callback<DatePicker, DateCell> dayCellFactory = new Callback<>() {
                    @Override
                    public DateCell call(final DatePicker datePicker) {
                        return new DateCell() {

                            @Override
                            public void updateItem(LocalDate item, boolean empty) {
                                super.updateItem(item, empty);
                                setDisable(true);
                                setStyle("-fx-background-color: #ffc0cb;");

                                for (int i = 0; i < flightDates.size(); i++)
                                    if (item.isEqual(LocalDate.parse(flightDates.get(i)))) {
                                        setDisable(false);
                                        setStyle("-fx-background-color: limegreen");
                                    }
                                if (item.isEqual(departureDatePicker.getValue()))
                                    setStyle("-fx-border-color: white");
                            }
                        };
                    }
                };
                departureDatePicker.setValue(LocalDate.parse(flightDates.get(0)));
                departureDatePicker.setDayCellFactory(dayCellFactory);
            }catch (Exception e) {
                departureDatePicker.setValue(null);
                priceLabelObs.setText("");
            }
    }

    public static boolean flightAvailable(FlightTable flightTable) {
        boolean ok = false;
        for(Flight flight : FlightData.getFlight()) {
            if (flight.getFlightId() == flightTable.getFlightId()) {
                if (flight.getEconomyLeft() >0 || flight.getCoachLeft() >0 || flight.getFirstClassLeft() >0)
                    ok = true;
                break;
            }
        }
        return ok;
    }

    public static boolean isInputValid() {
        String error = "";

        if (customerComboBox == null || customerComboBox.getSelectionModel().isEmpty()) {
            error += "Please select customer\n";
        }
        if (routeComboBox == null || routeComboBox.getSelectionModel().isEmpty()) {
            error += "Please select route\n";
        }
        if (error.equalsIgnoreCase(""))
            return true;
        else {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.initOwner(MainControl.getWindow());
            alert.setHeaderText("Booking is invalid!");
            alert.setContentText(error);
            alert.showAndWait();
            return false;
        }
    }

    public static Booking getBookings() {
        return bookings;
    }

    public static boolean isOkPressed() {
        return okPressed;
    }
}

