package Presentation;

import Application.DataTypes.Customer;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;

public class ViewCustomersScene {

    private static Pane layout;
    private static Scene scene;
    private static TableView<Customer> tableView;
    private static Button backButtons, addButton, editButton;
    private static TableColumn<Customer, Integer> idColumn, ageColumn;
    private static TableColumn<Customer, String> firstNameColumn, lastNameColumn, passportColumn, phoneColumn;
    private static TextField searchBar;
    private static HBox buttonLayout;

    public static void initialize() {
        idColumn = new TableColumn<>("ID");
        idColumn.setMinWidth(60);
        idColumn.setMaxWidth(70);
        idColumn.setCellValueFactory(cellData -> cellData.getValue().customerIdProperty().asObject());;

        firstNameColumn = new TableColumn("First Name");
        firstNameColumn.setCellValueFactory(cellData -> cellData.getValue().firstNameProperty());
        lastNameColumn = new TableColumn<>("Last Name");
        lastNameColumn.setCellValueFactory(cellData -> cellData.getValue().lastNameProperty());
        ageColumn = new TableColumn("Age");
        ageColumn.setCellValueFactory(cellData -> cellData.getValue().ageProperty().asObject());
        phoneColumn = new TableColumn("Phone Number");
        phoneColumn.setCellValueFactory(cellData -> cellData.getValue().phoneNrProperty());
        passportColumn = new TableColumn("Passport Number");
        passportColumn.setCellValueFactory(cellData -> cellData.getValue().passportNumberProperty());

        tableView = new TableView<>();
        tableView.setMinSize(1116,591);
        tableView.relocate(42,32);
        tableView.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        tableView.getColumns().addAll(idColumn, firstNameColumn, lastNameColumn, ageColumn, phoneColumn, passportColumn);

        searchBar = new TextField();
        searchBar.setPromptText("search");
        searchBar.setMinWidth(545);
        searchBar.relocate(42,642);

        backButtons = new Button("Back");
        addButton = new Button("Add..");
        editButton = new Button("Edit..");
        buttonLayout = new HBox(20);
        buttonLayout.setAlignment(Pos.CENTER);
        buttonLayout.relocate(862,642);
        buttonLayout.getChildren().addAll(addButton, editButton, backButtons);

        layout = new Pane();
        layout.getChildren().addAll(tableView, searchBar,buttonLayout);
        scene = new Scene(layout, 1200, 700);
        scene.getStylesheets().add("/Presentation/style.css");

        System.out.println("customers scene initialized");
    }

    public static TableColumn<Customer, String> getFirstNameColumn() {
        return firstNameColumn;
    }

    public static TableColumn<Customer, String> getLastNameColumn() {
        return lastNameColumn;
    }

    public static Pane getLayout() {
        return layout;
    }

    public static Scene getScene() {
        return scene;
    }

    public static TableView getTableView() {
        return tableView;
    }

    public static TableColumn getIdColumn() {
        return idColumn;
    }

    public static TableColumn getNameColumn() {
        return firstNameColumn;
    }

    public static TableColumn getAgeColumn() {
        return ageColumn;
    }

    public static TableColumn getPhoneColumn() {
        return phoneColumn;
    }

    public static TableColumn getPassportColumn() {
        return passportColumn;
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
}

