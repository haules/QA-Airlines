package Application.DataTypes;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Customer {

    private IntegerProperty customerId, age;
    private StringProperty firstName, lastName, phoneNr, passportNumber;

    public Customer() {
        customerId = new SimpleIntegerProperty();
        age = new SimpleIntegerProperty(0);
        firstName = new SimpleStringProperty("");
        lastName = new SimpleStringProperty("");
        phoneNr = new SimpleStringProperty("");
        passportNumber = new SimpleStringProperty("");

    }

    public Customer(int customerId, int age, String passportNumber, String firstName, String lastName, String phoneNr) {
        this.customerId = new SimpleIntegerProperty(customerId);
        this.age = new SimpleIntegerProperty(age);
        this.passportNumber = new SimpleStringProperty(passportNumber);
        this.firstName = new SimpleStringProperty(firstName);
        this.lastName = new SimpleStringProperty(lastName);
        this.phoneNr = new SimpleStringProperty(phoneNr);

    }

    public int getCustomerId() {
        return customerId.get();
    }

    public IntegerProperty customerIdProperty() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId.set(customerId);
    }

    public int getAge() {
        return age.get();
    }

    public IntegerProperty ageProperty() {
        return age;
    }

    public void setAge(int age) {
        this.age.set(age);
    }

    public String getPassportNumber() {
        return passportNumber.get();
    }

    public StringProperty passportNumberProperty() {
        return passportNumber;
    }

    public void setPassportNumber(String passportNumber) {
        this.passportNumber.set(passportNumber);
    }

    public String getFirstName() {
        return firstName.get();
    }

    public StringProperty firstNameProperty() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName.set(firstName);
    }

    public String getLastName() {
        return lastName.get();
    }

    public StringProperty lastNameProperty() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName.set(lastName);
    }

    public String getPhoneNr() {
        return phoneNr.get();
    }

    public StringProperty phoneNrProperty() {
        return phoneNr;
    }

    public void setPhoneNr(String phoneNr) {
        this.phoneNr.set(phoneNr);
    }

    @Override
    public String toString() {
        return "Customer{" +
                "customer_id=" + customerId +
                ", age=" + age +
                ", passport_number=" + passportNumber +
                ", first_name=" + firstName +
                ", last_name=" + lastName +
                ", phone_nr" + phoneNr +
                '}';
    }

}

