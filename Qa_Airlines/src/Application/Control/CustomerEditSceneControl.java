package Application.Control;

import Application.DataTypes.Customer;
import Presentation.CustomerEditScene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

public class CustomerEditSceneControl {

    private static Button okButton, cancelButton;
    private static TextField fNameTxt, lNameTxt, ageTxt, phone_nrTxt, passport_nrTxt;
    private static Customer customer = new Customer();
    private static boolean okIsPressed = false;

    //initialization of fields
    public static void initialize(){

        okButton = CustomerEditScene.getOkB();
        okButton.setOnAction(e-> handle_okButton());

        cancelButton = CustomerEditScene.getCancelB();
        cancelButton.setOnAction(e -> handle_cancelB());

        fNameTxt = CustomerEditScene.getFirstNameT();
        lNameTxt = CustomerEditScene.getLastNameT();
        ageTxt = CustomerEditScene.getAgeT();
        phone_nrTxt = CustomerEditScene.getPhoneNumberT();
        passport_nrTxt = CustomerEditScene.getPassportNumberT();
    }

    public static void setCustomer(Customer customer){
        CustomerEditSceneControl.customer = customer;
        fNameTxt.setText(CustomerEditSceneControl.customer.getFirstName());
        lNameTxt.setText(CustomerEditSceneControl.customer.getLastName());
        ageTxt.setText(Integer.toString(CustomerEditSceneControl.customer.getAge()));
        passport_nrTxt.setText(CustomerEditSceneControl.customer.getPassportNumber());
        phone_nrTxt.setText(CustomerEditSceneControl.customer.getPhoneNr());
    }

    public static void handle_okButton(){
        if(isInputValid()){
            customer.setFirstName(fNameTxt.getText());
            customer.setLastName(lNameTxt.getText());
            customer.setPassportNumber(passport_nrTxt.getText());
            customer.setPhoneNr(phone_nrTxt.getText());
            customer.setAge(Integer.parseInt(ageTxt.getText()));
            okIsPressed = true;
            CustomerEditScene.getDialogStage().close();
        }
    }

    public static void handle_cancelB(){
        okIsPressed = false;
        CustomerEditScene.getDialogStage().close();
    }

    public static boolean isInputValid(){
        String error = "";

        if(fNameTxt == null || fNameTxt.getText().isEmpty())
            error += "First name is invalid!\n";
        if(lNameTxt == null || lNameTxt.getText().isEmpty())
            error += "Last name is invalid!\n";
        if(ageTxt == null || ageTxt.getText().isEmpty())
            error += "Age is invalid!\n";
        else
            try{
                Integer.parseInt(ageTxt.getText());
            } catch(NumberFormatException e){
                error += "Age is invalid!\n";
            }

        if(phone_nrTxt == null || phone_nrTxt.getText().isEmpty())
            error +="Phone number is invalid!\n";
        if(passport_nrTxt == null || passport_nrTxt.getText().isEmpty())
            error += "Passport number is invalid!\n";
        if(error.equals(""))
            return true;
        else{
            Alert alert = new Alert((Alert.AlertType.WARNING));
            alert.initOwner(MainControl.getWindow());
            alert.setContentText(error);
            alert.setHeaderText("Input is invalid!");
            alert.showAndWait();
            return false;
        }
    }

    public static Customer getCustomer(){ return customer; }

    public static boolean isOkIsPressed(){ return okIsPressed; }

}

