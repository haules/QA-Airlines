package DataAccess;

import Application.DataTypes.Admin;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

public class AdminData {

    private static ArrayList<Admin> admins;
    private static Statement statement;

    public static ArrayList<Admin> getAdmins(){
        admins = new ArrayList<>();

        try{
            statement = DataConnection.getConnection().createStatement();
            ResultSet resultSet = statement.executeQuery("SELECT * FROM admin");
            if(resultSet != null)
                while (resultSet.next()) {
                    Admin admin = new Admin();
                    admin.setAdminId(resultSet.getInt(1));
                    admin.setFirstName(resultSet.getString(2));
                    admin.setLastName(resultSet.getString(3));
                    admin.setPassword(resultSet.getString(4));
                    admins.add(admin);
                }
        }catch(Exception e){
            e.printStackTrace();
        }
        return admins;
    }
}

