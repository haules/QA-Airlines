package Application.DataTypes;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class BookingTable {

    private IntegerProperty bookingId;
    private StringProperty departureDate, route, customer;

    public BookingTable() {
        bookingId = new SimpleIntegerProperty();
        departureDate = new SimpleStringProperty("");
        route = new SimpleStringProperty("");
        customer = new SimpleStringProperty("");
    }

    public BookingTable(int bookingId, String departureDate, String route, String customer) {
        this.bookingId = new SimpleIntegerProperty(bookingId);
        this.departureDate = new SimpleStringProperty(departureDate);
        this.route = new SimpleStringProperty(route);
        this.customer = new SimpleStringProperty(customer);
    }

    public int getBookingId() {
        return bookingId.get();
    }

    public IntegerProperty bookingIdProperty() {
        return bookingId;
    }

    public void setBookingId(int bookingId) {
        this.bookingId.set(bookingId);
    }

    public String getDepartureDate() {
        return departureDate.get();
    }

    public StringProperty departureDateProperty() {
        return departureDate;
    }

    public void setDepartureDate(String departureDate) {
        this.departureDate.set(departureDate);
    }

    public String getRoute() {
        return route.get();
    }

    public StringProperty routeProperty() {
        return route;
    }

    public void setRoute(String route) {
        this.route.set(route);
    }

    public String getCustomer() {
        return customer.get();
    }

    public StringProperty customerProperty() {
        return customer;
    }

    public void setCustomer(String customer) {
        this.customer.set(customer);
    }

    @Override
    public String toString() {
        return "BookingTable{" +
                "booking_id=" + bookingId +
                ", departure_date=" + departureDate +
                ", route=" + route +
                ", customer=" + customer +
                '}';
    }

}

