package DataAccess;

import Application.DataTypes.Flight;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.Alert;

import java.io.FileOutputStream;
import java.sql.ResultSet;
import java.sql.Statement;

public class FlightData {

    private static Statement statement;
    private static ObservableList<Flight> flights;

    public static ObservableList<Flight> getFlight(){
        flights = FXCollections.observableArrayList();
        try {
            statement = DataConnection.getConnection().createStatement();
            ResultSet rs = statement.executeQuery("SELECT* FROM flight");
            if (rs != null)
                while (rs.next()) {
                    Flight flight = new Flight();
                    flight.setFlightId(rs.getInt(1));
                    flight.setPlaneId(rs.getInt(2));
                    flight.setAirlineId(rs.getInt(3));
                    flight.setScheduleId(rs.getInt(4));
                    flight.setFirstClassLeft(rs.getInt(5));
                    flight.setCoachLeft(rs.getInt(6));
                    flight.setEconomyLeft(rs.getInt(7));
                    flight.setPrice(rs.getDouble(8));
                    flights.add(flight);
                }
        }catch(Exception e){
            e.printStackTrace();
        }
        return flights;
    }

    public static void insertFlight(Flight flight){
        try{
            statement.executeUpdate("INSERT INTO flight VALUE(default, " +
                    flight.getPlaneId() + ", " +
                    flight.getAirlineId() + ", " +
                    flight.getScheduleId() + ", " +
                    flight.getFirstClassLeft() + ", " +
                    flight.getCoachLeft() + ", " +
                    flight.getEconomyLeft() + ", " +
                    flight.getPrice() +");");
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public static void updateFlight(Flight flight){
        try{
            statement.executeUpdate("UPDATE flight SET plane_id = "+
                    flight.getPlaneId()+", schedule_id = "+
                    flight.getScheduleId()+", airline_id = "+
                    flight.getAirlineId()+", first_class_left = "+
                    flight.getFirstClassLeft()+", coach_left = "+
                    flight.getCoachLeft()+",economy_left = "+
                    flight.getEconomyLeft()+",price = "+
                    flight.getPrice()+" WHERE flight_id = "+
                    flight.getFlightId()+ ";");
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public static void exportFlights(){
        String filePath = "C:\\java\\testExportFile.txt";
        try{
            FileOutputStream out = new FileOutputStream(filePath);
            for(Flight f : flights) {
                String flightData = f.toString();
                out.write(flightData.getBytes());
            }
            out.close();
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setContentText("Flights exported!");
            alert.setHeaderText("Success!");
            alert.showAndWait();
        }catch (Exception e){
            e.printStackTrace();
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setContentText("C Drive cannot be written");
            alert.setHeaderText("Failed!");
            alert.showAndWait();
        }
    }
}

