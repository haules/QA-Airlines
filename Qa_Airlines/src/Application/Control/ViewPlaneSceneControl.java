package Application.Control;

import Application.DataTypes.Plane;
import DataAccess.PlaneData;
import Presentation.ViewPlaneScene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TableView;

public class ViewPlaneSceneControl {

    private static TableView<Plane> tableView;
    private static Button addButton;
    private static Button backButton;
    private static Button editButton;
    private static Button exportPlaneB;

    public static void initialize(){
        tableView = ViewPlaneScene.getTable();
        tableView.setItems(PlaneData.getPlanes());

        addButton =  ViewPlaneScene.getAddButton();
        addButton.setOnAction(e -> handle_addButton());

        backButton = ViewPlaneScene.getBackButton();
        backButton.setOnAction(e -> handle_backButton());

        editButton = ViewPlaneScene.getEditButton();
        editButton.setOnAction(e -> handle_editButton());

        exportPlaneB = ViewPlaneScene.getExportPlaneB();
        exportPlaneB.setOnAction(event -> handle_exportButton());

    }

    public static void handle_addButton(){
        Plane plane = new Plane();
        boolean okPressed = MainControl.showPlaneEditScene(plane);
        if(okPressed) {
            plane = PlaneEditSceneControl.getPlane();
            PlaneData.insertPlanes(plane);
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.initOwner(MainControl.getWindow());
            alert.setContentText("Plane is added!");
            alert.showAndWait();
            System.out.println("new plane is added");
        }
    }

    public static void handle_editButton(){
        Plane plane = tableView.getSelectionModel().getSelectedItem();
        if(plane!=null){
            boolean okPressed = MainControl.showPlaneEditScene(plane);
            if(okPressed){
                plane = PlaneEditSceneControl.getPlane();
                PlaneData.updatePlane(plane);
                Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
                alert.initOwner(MainControl.getWindow());
                alert.setContentText("Plane has been edited!");
                alert.showAndWait();
                System.out.println("a plane has been edited");
            }
        }else {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.initOwner(MainControl.getWindow());
            alert.setHeaderText("Please select plane!");
            alert.setContentText("No plane is selected!");
            alert.showAndWait();
        }
    }

    public  static  void handle_exportButton() {
        PlaneData.getPlanes();
        PlaneData.exportPlanes();
    }

    public static void handle_backButton(){
        MainControl.showMenuScene();
    }
}

