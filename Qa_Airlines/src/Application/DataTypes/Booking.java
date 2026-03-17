package Application.DataTypes;

import javafx.beans.property.*;

public class Booking {

    private IntegerProperty bookingId, customerId, flightId;
    private StringProperty fareClass;

    public Booking() {
        bookingId = new SimpleIntegerProperty();
        customerId = new SimpleIntegerProperty();
        flightId = new SimpleIntegerProperty();
        fareClass = new SimpleStringProperty("");
    }

    public Booking(int bookingId, int customerId, int flightId, String fareClass) {
        this.bookingId = new SimpleIntegerProperty(bookingId);
        this.customerId = new SimpleIntegerProperty(customerId);
        this.flightId = new SimpleIntegerProperty(flightId);
        this.fareClass = new SimpleStringProperty(fareClass);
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

    public int getCustomerId() {
        return customerId.get();
    }

    public IntegerProperty customerIdProperty() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId.set(customerId);
    }

    public int getFlightId() {
        return flightId.get();
    }

    public IntegerProperty flightIdProperty() {
        return flightId;
    }

    public void setFlightId(int flightId) {
        this.flightId.set(flightId);
    }

    public String getFareClass() {
        return fareClass.get();
    }

    public StringProperty fareClassProperty() {
        return fareClass;
    }

    public void setFareClass(String fareClass) {
        this.fareClass.set(fareClass);
    }

    @Override
    public String toString() {
        return "Booking{" +
                "booking_id=" + bookingId +
                ", customer_id=" + customerId +
                ", flight_id=" + flightId +
                ", fare_class=" + fareClass +
                ", reserved=" +
                '}';
    }

}

