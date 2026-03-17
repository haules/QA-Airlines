package DataAccess;

import java.sql.Connection;
import java.sql.DriverManager;

public class DataConnection {

    private static Connection connection;
    private static String JDBC_DRIVER = "com.mysql.jdbc.Driver";
    private static final String DATABASE_URL = "jdbc:mysql://localhost/qa_airlines";
    private static String userName = UserPass.getUserName();
    private static String password = UserPass.getPassword();

    public static void connect() {
        try {
            Class.forName(JDBC_DRIVER);
            connection = DriverManager.getConnection(DATABASE_URL, userName, password);
            System.out.println("database connection success");
        }catch (Exception e) {
            e.printStackTrace();
            System.out.println("problem with database connection");
        }
    }

    public static Connection getConnection() {
        return connection;
    }
}

