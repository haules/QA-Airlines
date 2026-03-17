package Application.Control;

import Application.DataTypes.*;
import DataAccess.*;
import Presentation.FlightsEditScene;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.*;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import java.sql.Date;
import java.time.LocalDate;

public class FlightEditSceneControl {

    private static TextField priceTF;
    private static ComboBox<String> routeCombo, departureTime, arrivalTime;
    private static Flight flights;
    private static FlightTable flightTable;
    private static ComboBox<Integer> planeId;
    private static boolean okIsPressed = false;
    private static DatePicker departureDate;
    private static Button okButton, cancelButton;



    //initialize
    public static void initialize(){

        priceTF = FlightsEditScene.getPriceTxt();

        routeCombo = FlightsEditScene.getRouteComboBox();
        for(Airline airline: AirlineData.getAirlines()){
            if(!routeCombo.getItems().contains(airline.getDepartureCity() + " -> " + airline.getArrivalCity()))
                routeCombo.getItems().add(airline.getDepartureCity() + " -> " + airline.getArrivalCity());
        }

        planeId = FlightsEditScene.getPlaneId();
        for(Plane plane : PlaneData.getPlanes()){
            if(!planeId.getItems().contains(plane.getPlaneId()))
                planeId.getItems().add(plane.getPlaneId());
        }

        departureTime = FlightsEditScene.getDepartureTime();
        arrivalTime = FlightsEditScene.getArrivalTime();

        ObservableList<String> times = FXCollections.observableArrayList();
        for(int i=1; i<=24; i++) {
            times.add(i + ":00");
        }

        departureTime.setItems(times);
        arrivalTime.setItems(times);
        departureDate = FlightsEditScene.getDepartureDate();
        okButton = FlightsEditScene.getOkButton();
        okButton.setOnAction(e -> handle_okB());
        cancelButton = FlightsEditScene.getCancelButton();
        cancelButton.setOnAction(e-> handleClose());

    }

    public static void setFlight(FlightTable flightTable,Flight flight){
        FlightEditSceneControl.flightTable = flightTable;
        FlightEditSceneControl.flights = flight;

        for(Flight flight1 : FlightData.getFlight()) {
            if (flight1.getFlightId() == FlightEditSceneControl.flightTable.getFlightId()) {
                FlightEditSceneControl.flights = flight1;
                break;
            }
        }

        Schedule schedule = new Schedule();
        for(Schedule s : ScheduleData.getSchedules()) {
            if (s.getScheduleId() == FlightEditSceneControl.flights.getScheduleId()) {
                schedule = s;
                break;
            }
        }
        routeCombo.setValue(FlightEditSceneControl.flightTable.getDepartureCity() + " -> " + flightTable.getArrivalCity());
        planeId.setValue(FlightEditSceneControl.flights.getPlaneId());
        departureDate.setValue(LocalDate.parse(FlightEditSceneControl.flightTable.getDepartureDate()));
        departureTime.setValue(schedule.getDepartureTime());
        arrivalTime.setValue(schedule.getArrivalTime());
        priceTF.setText(Double.toString(FlightEditSceneControl.flightTable.getPrice()));
    }

    public static void handle_okB(){
        if(isInputValid()){
            flights.setPlaneId(planeId.getValue());
            String route = routeCombo.getValue();
            for(Airline airline : AirlineData.getAirlines()){
                if((airline.getDepartureCity() + " -> " + airline.getArrivalCity()).equalsIgnoreCase(route)){
                    flights.setAirlineId(airline.getAirlineId());
                }
            }

            Schedule schedule = new Schedule();
            schedule.setDepartureTime(departureTime.getValue());
            schedule.setArrivalTime(arrivalTime.getValue());
            schedule.setDepartureDate(Date.valueOf(departureDate.getValue()));
            schedule.setArrivalDate(Date.valueOf(departureDate.getValue()));
            ScheduleData.insertSchedule(schedule);

            for(Schedule schedule1: ScheduleData.getSchedules())
                if(schedule1.getDepartureDate().equals(schedule.getDepartureDate()) && schedule1.getArrivalDate().equals(schedule.getArrivalDate()))
                    flights.setScheduleId(schedule1.getScheduleId());

            flights.setPrice(Double.parseDouble(priceTF.getText()));

            okIsPressed = true;
            FlightsEditScene.getDialogStage().close();
        }
    }


    public static void handleClose(){
        okIsPressed = false;
        FlightsEditScene.getDialogStage().close();
    }

    public static boolean isInputValid(){
        String error = "";
        if(routeCombo.getValue().equalsIgnoreCase(" -> "))
            error += "Route is invalid!\n";

        try {
            if(Double.parseDouble(priceTF.getText()) < 10)
                error+="Invalid price!\n";
            Double.parseDouble(priceTF.getText());
        }catch(NumberFormatException e){
            error += "Invalid price!\n";
        }

        if(error.equals(""))
            return true;
        else {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.initOwner(FlightsEditScene.getDialogStage());
            alert.setContentText(error);
            alert.setHeaderText("Input is invalid!");
            alert.showAndWait();
            return false;
        }
    }


    //getters
    public static Flight getFlights() {
        return flights;
    }

    public static boolean isOkIsPressed(){ return okIsPressed; }

}

