package DataAccess;

import Application.DataTypes.Plane;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.Alert;

import java.io.FileOutputStream;
import java.sql.*;

public class PlaneData {

    private static Statement statement;
    private static ObservableList<Plane> planes;

    public static ObservableList<Plane> getPlanes(){
        planes = FXCollections.observableArrayList();
        try{
            statement = DataConnection.getConnection().createStatement();
            ResultSet rs = statement.executeQuery("SELECT* FROM plane");
            if(rs != null)
                while (rs.next()) {
                    Plane plane = new Plane();
                    plane.setPlaneId(rs.getInt(1));
                    plane.setFirstClass(rs.getInt(3));
                    plane.setCoach(rs.getInt(4));
                    plane.setEconomy(rs.getInt(5));
                    plane.setPlaneName(rs.getString(2));
                    planes.add(plane);
                }
        } catch(Exception e){
            e.printStackTrace();
        }
        return planes;
    }

    public static void insertPlanes(Plane plane){
        try{
            statement.executeUpdate("INSERT INTO plane VALUE (default, '" +
                    plane.getPlaneName() + "', " +
                    plane.getFirstClass() + ", " +
                    plane.getCoach() + ", " +
                    plane.getEconomy() + ");");
            planes.add(plane);
            plane.setPlaneId(planes.indexOf(plane) + 1);
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public static void updatePlane(Plane plane){
        try{
            statement.executeUpdate("UPDATE plane SET plane_name = '" +
                    plane.getPlaneName() + "', first_class = " +
                    plane.getFirstClass() + ", coach = " +
                    plane.getCoach() + ", economy = " +
                    plane.getEconomy() + " WHERE plane_id = " +
                    plane.getPlaneId() + ";");
            planes.set(plane.getPlaneId() - 1, plane);
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public static void exportPlanes(){
        String filePath = "C:\\Exported_Planes.txt";
        try{
            FileOutputStream out = new FileOutputStream(filePath);
            for(Plane p : planes){
                String planesData = p.toString();
                out.write(planesData.getBytes());
            }
            out.close();
        }catch (Exception e){
            e.printStackTrace();
        }
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setContentText("Planes Exported!");
        alert.setHeaderText("Success!");
        alert.showAndWait();
    }
}
