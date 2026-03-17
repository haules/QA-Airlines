package Application.DataTypes;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Airline {

    private IntegerProperty airlineId;
    private StringProperty departureCity, arrivalCity;

    public Airline(){
        airlineId = new SimpleIntegerProperty();
        departureCity = new SimpleStringProperty("");
        arrivalCity = new SimpleStringProperty("");
    }

    public Airline(int airlineId, String departureCity, String arrivalCity){
        this.airlineId = new SimpleIntegerProperty(airlineId);
        this.departureCity = new SimpleStringProperty(departureCity);
        this.arrivalCity = new SimpleStringProperty(arrivalCity);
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

    @Override
    public String toString() {
        return "Airline{" +
                "airline_id=" + airlineId +
                ", departure_city=" + departureCity +
                ", arrival_city=" + arrivalCity +
                '}';
    }

}

