package Application.DataTypes;

import javafx.beans.property.*;

public class FlightTable {

    private IntegerProperty flightId, economyLeft, coachLeft, firstClassLeft;
    private StringProperty departureDate, departureCity, arrivalCity;
    private DoubleProperty price;

    public FlightTable() {
        flightId = new SimpleIntegerProperty(0);
        economyLeft = new SimpleIntegerProperty(0);
        coachLeft = new SimpleIntegerProperty(0);
        firstClassLeft = new SimpleIntegerProperty(0);
        departureDate = new SimpleStringProperty("");
        departureCity = new SimpleStringProperty("");
        arrivalCity = new SimpleStringProperty("");
        price = new SimpleDoubleProperty(0);
    }

    public FlightTable(String departureDate) {
        this.departureDate = new SimpleStringProperty(departureDate);
        flightId = new SimpleIntegerProperty(0);
        economyLeft = new SimpleIntegerProperty(0);
        coachLeft = new SimpleIntegerProperty(0);
        firstClassLeft = new SimpleIntegerProperty(0);
        departureCity = new SimpleStringProperty("");
        arrivalCity = new SimpleStringProperty("");
        price = new SimpleDoubleProperty(0);
    }

    public FlightTable(String departureDate, String departureCity, String arrivalCity, double price, int flightId, int economyLeft, int coachLeft, int firstClassLeft){
        this.departureDate = new SimpleStringProperty(departureDate);
        this.departureCity = new SimpleStringProperty(departureCity);
        this.arrivalCity = new SimpleStringProperty(arrivalCity);
        this.price = new SimpleDoubleProperty(price);
        this.flightId = new SimpleIntegerProperty(flightId);
        this.firstClassLeft = new SimpleIntegerProperty(firstClassLeft);
        this.coachLeft = new SimpleIntegerProperty(coachLeft);
        this.economyLeft = new SimpleIntegerProperty(economyLeft);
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

    public int getEconomyLeft() {
        return economyLeft.get();
    }

    public IntegerProperty economyLeftProperty() {
        return economyLeft;
    }

    public void setEconomyLeft(int economyLeft) {
        this.economyLeft.set(economyLeft);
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

    public int getFirstClassLeft() {
        return firstClassLeft.get();
    }

    public IntegerProperty firstClassLeftProperty() {
        return firstClassLeft;
    }

    public void setFirstClassLeft(int firstClassLeft) {
        this.firstClassLeft.set(firstClassLeft);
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

    public String getDepartureCity() {
        return departureCity.get();
    }

    public StringProperty departureCityProperty() {
        return departureCity;
    }

    public void setDepartureCity(String departureCity) {
        this.departureCity.set(departureCity);
    }

    public String getArrivalCity() {
        return arrivalCity.get();
    }

    public StringProperty arrivalCityProperty() {
        return arrivalCity;
    }

    public void setArrivalCity(String arrivalCity) {
        this.arrivalCity.set(arrivalCity);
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
        return "FlightTable{" +
                "flight_id=" + flightId +
                ", economyLeft=" + economyLeft +
                ", coachLeft=" + coachLeft +
                ", first_classLeft=" + firstClassLeft +
                ", departure_date=" + departureDate +
                ", departure_city=" + departureCity +
                ", arrival_city=" + arrivalCity +
                ", price=" + price +
                '}';
    }
}

