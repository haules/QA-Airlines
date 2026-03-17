package Application.Control;

import Application.DataTypes.Admin;
import DataAccess.AdminData;
import Presentation.LoginScene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

import java.util.ArrayList;

public class LoginSceneControl {

    private static Button loginButton;
    private static ArrayList<Admin> admins;
    private static String username;
    private static String password;
    private static TextField usernameTxt;
    private static TextField passwordTxt;

    public static void initialize(){
        usernameTxt = LoginScene.getUsernameField();
        passwordTxt = LoginScene.getPasswordField();
        admins = AdminData.getAdmins();
        loginButton = LoginScene.getLoginButton();
        loginButton.setDefaultButton(true);
        loginButton.setOnAction(e->{
            username = usernameTxt.getText();
            password = passwordTxt.getText();
            handle_loginButton();
        });
    }

    public static void handle_loginButton(){
        int ok = 0;
        if(isInputValid()) {
            for(Admin admin : AdminData.getAdmins()) {
                if (admin.getAdminId() == Integer.parseInt(username) && admin.getPassword().equalsIgnoreCase(password)){
                    MainControl.showMenuScene();
                    ok = 1;
                    break;
                }
            }
            if(ok == 0) {
                usernameTxt.clear();
                passwordTxt.clear();
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setHeaderText("Login has failed");
                alert.setContentText("Credentials are incorrect");
                alert.initOwner(MainControl.getWindow());
                alert.showAndWait();
            }
        }
    }

    public static boolean isInputValid(){
        String error = "";

        if(username.isEmpty())
            error+="Please insert the username!\n";
        else try{
            Integer.parseInt(username);
        }
        catch(NumberFormatException e){
            error +="Please insert a username!\n";
        }
        if(password.isEmpty())
            error += "Please insert a password!\n";
        if(error.equals(""))
            return true;
        else{
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setContentText(error);
            alert.setHeaderText("Input is invalid!");
            alert.initOwner(MainControl.getWindow());
            alert.showAndWait();
            return false;
        }
    }
}

