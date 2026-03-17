package Application.Control;

import Application.DataTypes.Plane;
import Presentation.PlaneEditScene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

public class PlaneEditSceneControl {

    private static Button okButton;
    private static Plane plane = new Plane();
    private static boolean okIsPressed = false;
    private static Button cancelButton;
    private static TextField planeNameTxt, firstClassTxt, coachTxt, economyTxt;

    public static void initialize(){
        okButton = PlaneEditScene.getOkButtons();
        okButton.setOnAction(e -> handle_okB());

        cancelButton = PlaneEditScene.getCancelButton();
        cancelButton.setOnAction(e -> handleClose());

        planeNameTxt = PlaneEditScene.getPlaneNameT();
        firstClassTxt = PlaneEditScene.getFirstClassT();
        coachTxt = PlaneEditScene.getCoachT();
        economyTxt = PlaneEditScene.getEconomyT();
    }

    public static void setPlane(Plane plane) {
        PlaneEditSceneControl.plane = plane;

        planeNameTxt.setText(PlaneEditSceneControl.plane.getPlaneName());
        firstClassTxt.setText(Integer.toString(PlaneEditSceneControl.plane.getFirstClass()));
        coachTxt.setText(Integer.toString(PlaneEditSceneControl.plane.getCoach()));
        economyTxt.setText(Integer.toString(PlaneEditSceneControl.plane.getEconomy()));
    }

    public static void handle_okB(){
        if(isInputValid()){
            plane.setPlaneName(planeNameTxt.getText());
            plane.setFirstClass(Integer.parseInt(firstClassTxt.getText()));
            plane.setCoach(Integer.parseInt(coachTxt.getText()));
            plane.setEconomy(Integer.parseInt(economyTxt.getText()));
            okIsPressed = true;
            PlaneEditScene.getDialogStage().close();
        }
    }

    public static void handleClose(){
        okIsPressed = false;
        PlaneEditScene.getDialogStage().close();
    }

    public static boolean isInputValid(){
        String error = "";

        if(planeNameTxt == null || planeNameTxt.getText().isEmpty())
            error += "Plane name is invalid!\n";
        if(firstClassTxt == null || firstClassTxt.getText().isEmpty())
            error += "First class - seat number invalid!\n";
        else
            try{Integer.parseInt(firstClassTxt.getText());}
            catch(NumberFormatException e){
                error += "First class - seat number invalid\n";
            }
        if(coachTxt == null || coachTxt.getText().isEmpty())
            error += "Coach class - seat number invalid!\n";
        else
            try{Integer.parseInt(coachTxt.getText());}
            catch(NumberFormatException e){
                error += "Coach class - seat number invalid!\n";
            }
        if(economyTxt == null || economyTxt.getText().isEmpty())
            error += "Economy class - seat number invalid!\n";
        else
            try{Integer.parseInt(economyTxt.getText());}
            catch(NumberFormatException e){
                error += "Economy class - seat number invalid!\n";
            }
        if(error.equals(""))
            return true;
        else{
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.initOwner(MainControl.getWindow());
            alert.setContentText(error);
            alert.setHeaderText("Input is invalid!");
            alert.showAndWait();
            return false;
        }
    }

    public static Plane getPlane() {
        return plane;
    }

    public static boolean isOkIsPressed() {
        return okIsPressed;
    }
}

