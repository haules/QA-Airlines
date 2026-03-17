package Presentation;

import Application.DataTypes.FlightTable;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;

public class ViewFlightsScene {

    private static Pane layout;
    private static Scene scene;
    private static TableView<FlightTable> table;
    private static TableColumn<FlightTable, Integer> flightIdColumn, economyColumn, coachColumn, firstClassColumn;
    private static TableColumn<FlightTable, String> departureDateColumn, departureCityColumn, arrivalCityColumn;
    private static TableColumn<FlightTable, Double> priceColumn;
    private static TextField searchBar;
    private static HBox buttonLayout;
    private static Button backButtons, addButton, editButton, exportFlightsButton;

    public static void initialize() {

        table = new TableView<>();
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        table.setMinSize(1116,591);
        table.relocate(42,32);

        flightIdColumn = new TableColumn<>("ID");
        flightIdColumn.setCellValueFactory(cellData -> cellData.getValue().flightIdProperty().asObject());
        flightIdColumn.setMaxWidth(70);
        flightIdColumn.setMinWidth(60);

        departureDateColumn = new TableColumn<>("Departure date");
        departureDateColumn.setCellValueFactory(cellData -> cellData.getValue().departureDateProperty());
        departureCityColumn = new TableColumn<>("Departure city");
        departureCityColumn.setCellValueFactory(cellData -> cellData.getValue().departureCityProperty());
        arrivalCityColumn = new TableColumn<>("Arrival city");
        arrivalCityColumn.setCellValueFactory(cellData -> cellData.getValue().arrivalCityProperty());
        priceColumn = new TableColumn<>("Basic price");
        priceColumn.setCellValueFactory(cellData -> cellData.getValue().priceProperty().asObject());
        economyColumn = new TableColumn<>("Eco seat");
        economyColumn.setCellValueFactory(cellData -> cellData.getValue().economyLeftProperty().asObject());
        coachColumn = new TableColumn<>("Coach seat");
        coachColumn.setCellValueFactory(cellData -> cellData.getValue().coachLeftProperty().asObject());
        firstClassColumn = new TableColumn<>("First seat");
        firstClassColumn.setCellValueFactory(cellData -> cellData.getValue().firstClassLeftProperty().asObject());

        table.getColumns().addAll(flightIdColumn, departureDateColumn, departureCityColumn, arrivalCityColumn,priceColumn,economyColumn,coachColumn, firstClassColumn);

        searchBar = new TextField();
        searchBar.setPromptText("search");
        searchBar.setMinWidth(545);
        searchBar.relocate(42,642);

        backButtons = new Button("Back");
        addButton = new Button("Add...");
        editButton = new Button("Edit...");
        exportFlightsButton = new Button("Export");

        buttonLayout = new HBox(20);
        buttonLayout.setAlignment(Pos.CENTER);
        buttonLayout.relocate(740,642);
        buttonLayout.getChildren().addAll(addButton, editButton, exportFlightsButton, backButtons);

        layout = new Pane();
        layout.getChildren().addAll(table, searchBar,buttonLayout);

        scene = new Scene(layout, 1200, 700);
        scene.getStylesheets().add("/Presentation/style.css");

        System.out.println("flights scene initialized");
    }

    public static Pane getLayout() {
        return layout;
    }

    public static Scene getScene() {
        return scene;
    }

    public static TableView<FlightTable> getTable() {
        return table;
    }

    public static TableColumn<FlightTable, Integer> getFlightIdColumn() {
        return flightIdColumn;
    }

    public static TableColumn<FlightTable, Integer> getEconomyColumn() {
        return economyColumn;
    }

    public static TableColumn<FlightTable, Integer> getCoachColumn() {
        return coachColumn;
    }

    public static TableColumn<FlightTable, Integer> getFirstClassColumn() {
        return firstClassColumn;
    }

    public static TableColumn<FlightTable, String> getDepartureDateColumn() {
        return departureDateColumn;
    }

    public static TableColumn<FlightTable, String> getDepartureCityColumn() {
        return departureCityColumn;
    }

    public static TableColumn<FlightTable, String> getArrivalCityColumn() {
        return arrivalCityColumn;
    }

    public static TableColumn<FlightTable, Double> getPriceColumn() {
        return priceColumn;
    }

    public static TextField getSearchBar() {
        return searchBar;
    }

    public static HBox getButtonLayout() {
        return buttonLayout;
    }

    public static Button getBackButtons() {
        return backButtons;
    }

    public static Button getAddButton() {
        return addButton;
    }

    public static Button getEditButton() {
        return editButton;
    }

    public static Button getExportFlightsButton() {
        return exportFlightsButton;
    }
}

