package Application.Control;

import Application.DataTypes.Customer;
import DataAccess.CustomerData;
import Presentation.ViewCustomersScene;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.*;

public class ViewCustomerSceneControl {

    private static ObservableList<Customer> customerObservableList;
    private static ObservableList<Customer> tableItems;
    private static TableView<Customer> tableView;
    private static TextField searchBar;
    private static Button backButton, addButton, editButton;

    public static void initialize(){
        tableView = ViewCustomersScene.getTableView();
        tableView.setItems(CustomerData.getCustomers());

        backButton = ViewCustomersScene.getBackButtons();
        backButton.setOnAction(e -> handle_backB());

        addButton = ViewCustomersScene.getAddButton();
        addButton.setOnAction(e -> handle_addB());

        editButton = ViewCustomersScene.getEditButton();
        editButton.setOnAction(e -> handle_editB());

        searchBar = ViewCustomersScene.getSearchBar();
        customerObservableList = tableView.getItems();
        initializeSearch();
    }

    public static void handle_addB() {
        Customer customer = new Customer();
        boolean okPressed = MainControl.showCustomerEditScene(customer);

        if(okPressed) {
            customer = CustomerEditSceneControl.getCustomer();
            CustomerData.insertCustomer(customer);
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.initOwner(MainControl.getWindow());
            alert.setContentText("Customer is added!");
            alert.showAndWait();

            System.out.println("New customer is added");
        }
    }

    public static void handle_editB(){
        Customer customer = tableView.getSelectionModel().getSelectedItem();
        if(customer != null) {
            boolean okPressed = MainControl.showCustomerEditScene(customer);
            if(okPressed) {
                customer = CustomerEditSceneControl.getCustomer();
                CustomerData.updateCustomer(customer);
                Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
                alert.initOwner(MainControl.getWindow());
                alert.setContentText("Customer is edited!");
                alert.showAndWait();

                System.out.println("A customer is edited");
            }
        }else{
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.initOwner(MainControl.getWindow());
            alert.setHeaderText("Select is customer!");
            alert.setContentText("No customer is selected!");
            alert.showAndWait();
        }
    }

    public static void initializeSearch(){
        searchBar.textProperty().addListener(observable -> {
            if (searchBar.textProperty().get().isEmpty()) {
                tableView.setItems(customerObservableList);
                return;
            }
            tableItems = FXCollections.observableArrayList();
            for(Customer customer : customerObservableList){
                if(customer.getFirstName().toUpperCase().contains(searchBar.getText().toUpperCase())||
                        customer.getLastName().toUpperCase().contains(searchBar.getText().toUpperCase())||
                        customer.getPassportNumber().toUpperCase().contains(searchBar.getText().toUpperCase())||
                        customer.getPhoneNr().contains(searchBar.getText())){

                    tableItems.add(customer);
                }
            }
            tableView.setItems(tableItems);
        });
    }

    public static void handle_backB(){
        MainControl.showMenuScene();
    }
}

