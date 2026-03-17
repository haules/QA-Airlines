package Application.DataTypes;

import javafx.beans.property.DoubleProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleIntegerProperty;

public class Flight {

    private IntegerProperty flightId, planeId, airlineId, scheduleId, firstClassLeft, coachLeft, economyLeft;
    private DoubleProperty price;

    public Flight() {
        flightId = new SimpleIntegerProperty(0);
        planeId = new SimpleIntegerProperty(1);
        scheduleId = new SimpleIntegerProperty(0);
        airlineId = new SimpleIntegerProperty(0);
        firstClassLeft = new SimpleIntegerProperty(0);
        coachLeft = new SimpleIntegerProperty(0);
        economyLeft = new SimpleIntegerProperty(0);
        price = new SimpleDoubleProperty(0);
    }

    public Flight(int flightId, int planeId, int airlineId, int scheduleId, int firstClassLeft, int coachLeft, int economyLeft, int price) {
        this.flightId = new SimpleIntegerProperty(flightId);
        this.planeId = new SimpleIntegerProperty(planeId);
        this.airlineId = new SimpleIntegerProperty(airlineId);
        this.scheduleId = new SimpleIntegerProperty(scheduleId);
        this.firstClassLeft = new SimpleIntegerProperty(firstClassLeft);
        this.coachLeft = new SimpleIntegerProperty(coachLeft);
        this.economyLeft = new SimpleIntegerProperty(economyLeft);
        this.price = new SimpleDoubleProperty(price);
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

    public int getPlaneId() {
        return planeId.get();
    }

    public IntegerProperty planeIdProperty() {
        return planeId;
    }

    public void setPlaneId(int planeId) {
        this.planeId.set(planeId);
    }

    public int getAirlineId() {
        return airlineId.get();
    }

    public IntegerProperty airlineIdProperty() {
        return airlineId;
    }

    public void setAirlineId(int airlineId) {
        this.airlineId.set(airlineId);
    }

    public int getScheduleId() {
        return scheduleId.get();
    }

    public IntegerProperty scheduleIdProperty() {
        return scheduleId;
    }

    public void setScheduleId(int scheduleId) {
        this.scheduleId.set(scheduleId);
    }

    public int getFirstClassLeft() {
        return firstClassLeft.get();
    }

    public IntegerProperty firstClassLeftProperty() {
        return firstClassLeft;
    }

    public void setFirstClassLeft(int firstClassLeft) {
        this.firstClassLeft.set(firstClassLeft);
    }

    public int getCoachLeft() {
        return coachLeft.get();
    }

    public IntegerProperty coachLeftProperty() {
        return coachLeft;
    }

    public void setCoachLeft(int coachLeft) {
        this.coachLeft.set(coachLeft);
    }

    public int getEconomyLeft() {
        return economyLeft.get();
    }

    public IntegerProperty economyLeftProperty() {
        return economyLeft;
    }

    public void setEconomyLeft(int economyLeft) {
        this.economyLeft.set(economyLeft);
    }

    public double getPrice() {
        return price.get();
    }

    public DoubleProperty priceProperty() {
        return price;
    }

    public void setPrice(double price) {
        this.price.set(price);
    }

    @Override
    public String toString() {
        return getFlightId()+","+ getAirlineId()+","+ getPlaneId()+","+ getScheduleId()+","+ getCoachLeft()+","+ getEconomyLeft()+","+ getFirstClassLeft()+","+getPrice()+"\n";
    }

}

