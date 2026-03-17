package DataAccess;

import Application.DataTypes.Customer;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.*;

public class CustomerData {

    private static Statement statement;
    private static ObservableList<Customer> customers;

    public static ObservableList<Customer> getCustomers(){
        customers = FXCollections.observableArrayList();
        try{
            statement = DataConnection.getConnection().createStatement();
            ResultSet rs = statement.executeQuery("SELECT* FROM customer");
            if(rs != null)
                while (rs.next()) {
                    Customer customer = new Customer();
                    customer.setCustomerId(rs.getInt(1));
                    customer.setFirstName(rs.getString(2));
                    customer.setLastName(rs.getString(3));
                    customer.setAge(rs.getInt(4));
                    customer.setPassportNumber(rs.getString(5));
                    customer.setPhoneNr(rs.getString(6));
                    customers.add(customer);
                }
        }catch(Exception e){
            e.printStackTrace();
        }
        return customers;
    }

    public static void insertCustomer(Customer customer){
        try{
            statement.executeUpdate("INSERT INTO customer VALUE(default, '"
                    + customer.getFirstName() + "', '" + customer.getLastName() + "', "
                    + customer.getAge() + ", '"
                    + customer.getPassportNumber() + "', '"
                    + customer.getPhoneNr() + "');");
            customers.add(customer);
            customer.setCustomerId(customers.indexOf(customer) + 1);
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public static void updateCustomer(Customer customer){
        try{
            statement.executeUpdate("UPDATE customer SET first_name = '" + customer.getFirstName() +"', last_name = '" + customer.getLastName() + "', age = " + customer.getAge() + ", passport_number = '" + customer.getPassportNumber() + "', phone_nr = '" + customer.getPhoneNr() + "' WHERE customer_id = " + customer.getCustomerId() + ";");
            customers.set(customer.getCustomerId() - 1, customer);
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}

