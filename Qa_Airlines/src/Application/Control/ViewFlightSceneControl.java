package Application.Control;

import Application.DataTypes.*;
import DataAccess.FlightData;
import DataAccess.FlightTableData;
import DataAccess.PlaneData;
import Presentation.ViewFlightsScene;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.*;

import java.time.LocalDate;

public class ViewFlightSceneControl {

    private static TableView<FlightTable> tableView;
    private static ObservableList<FlightTable> flightTables, tableItems;
    private static TextField searchBar;
    private static Button backButton, addButton, editButton, exportFlightsButton;

    public static void initialize(){

        tableView = ViewFlightsScene.getTable();
        tableView.setItems(FlightTableData.getFlightTableItems());

        backButton = ViewFlightsScene.getBackButtons();
        backButton.setOnAction(e -> handle_backB());

        addButton = ViewFlightsScene.getAddButton();
        addButton.setOnAction(e -> handle_addB());

        editButton = ViewFlightsScene.getEditButton();
        editButton.setOnAction(e -> handle_editB());

        exportFlightsButton = ViewFlightsScene.getExportFlightsButton();
        exportFlightsButton.setOnAction(event -> handle_exportFlightsB());

        searchBar = ViewFlightsScene.getSearchBar();
        flightTables = tableView.getItems();
        initializeSearch();

    }

    public static void handle_addB() {
        FlightTable flightTable = new FlightTable(LocalDate.now().toString());
        Flight flight = new Flight();
        boolean okPressed = MainControl.showFlightEditScene(flightTable,flight);
        if(okPressed) {
            flight = FlightEditSceneControl.getFlights();
            for(Plane p: PlaneData.getPlanes()){
                if(p.getPlaneId()==flight.getPlaneId()){
                    flight.setFirstClassLeft(p.getFirstClass());
                    flight.setCoachLeft(p.getCoach());
                    flight.setEconomyLeft(p.getEconomy());
                }
            }

            FlightData.insertFlight(flight);
            tableView.setItems(FlightTableData.getFlightTableItems());
            flightTables = tableView.getItems();
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.initOwner(MainControl.getWindow());
            alert.setContentText("Flight is added!");
            alert.showAndWait();
            System.out.println("A new flight is added");
        }
    }

    public static void handle_editB(){
        FlightTable flightTable = tableView.getSelectionModel().getSelectedItem();
        Flight flight = new Flight();
        if(flightTable != null) {
            boolean okPressed = MainControl.showFlightEditScene(flightTable, flight);
            if (okPressed) {
                flight = FlightEditSceneControl.getFlights();
                FlightData.updateFlight(flight);
                tableView.setItems(FlightTableData.getFlightTableItems());
                flightTables = tableView.getItems();
                Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
                alert.initOwner(MainControl.getWindow());
                alert.setContentText("Flight has been edited!");
                alert.showAndWait();

                System.out.println("a flight has been edited");
            }
        } else {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.initOwner(MainControl.getWindow());
            alert.setHeaderText("Please select flight!");
            alert.setContentText("No flight si selected!");
            alert.showAndWait();
        }
    }

    public static void handle_backB(){
        MainControl.showMenuScene();
    }

    public static void handle_exportFlightsB() {
        FlightData.getFlight();
        FlightData.exportFlights();
    }

    public static void initializeSearch(){
        searchBar.textProperty().addListener(observable -> {
            if (searchBar.textProperty().get().isEmpty()) {
                tableView.setItems(flightTables);
                return;
            }
            tableItems = FXCollections.observableArrayList();
            for(FlightTable f : flightTables){
                if(f.getDepartureCity().toUpperCase().contains(searchBar.getText().toUpperCase()) ||
                        f.getArrivalCity().toUpperCase().contains(searchBar.getText().toUpperCase())){
                    tableItems.add(f);
                }
            }
            tableView.setItems(tableItems);
        });
    }
}

