package DataAccess;

import Application.DataTypes.FlightTable;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.ResultSet;
import java.sql.Statement;

public class FlightTableData {

    private static Statement statement;
    private static ObservableList<FlightTable> flightTableItems;

    public static ObservableList<FlightTable> getFlightTableItems(){
        flightTableItems = FXCollections.observableArrayList();
        try{
            statement = DataConnection.getConnection().createStatement();
            ResultSet rs = statement.executeQuery("SELECT departure_date, departure_city, arrival_city, flight_id, price, first_class_left, coach_left, economy_left " +
                    "FROM flight f JOIN  schedule s " +
                    "ON f.schedule_id = s.schedule_id " +
                    "JOIN airline a " +
                    "ON f.airline_id = a.airline_id " +
                    "ORDER BY departure_date;");
            if(rs!=null)
                while(rs.next()){
                    FlightTable f = new FlightTable();
                    f.setDepartureDate(rs.getDate(1).toString());
                    f.setDepartureCity(rs.getString(2));
                    f.setArrivalCity(rs.getString(3));
                    f.setFlightId(rs.getInt(4));
                    f.setPrice(rs.getDouble(5));
                    f.setFirstClassLeft(rs.getInt(6));
                    f.setCoachLeft(rs.getInt(7));
                    f.setEconomyLeft(rs.getInt(8));
                    flightTableItems.add(f);
                }
        }catch(Exception e){
            e.printStackTrace();
        }
        return  flightTableItems;
    }
}

