package jdbcc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import config.AppConfig;


public class DatabaseConnection {

    public static Connection doConnection() {

        Connection con=null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            String url = AppConfig.DB_URL;
            String user = AppConfig.DB_USERNAME;
            String password = AppConfig.DB_PASSWORD;

            System.out.println("Driver Class loaded successfully");

            con=DriverManager.getConnection( url , user , password );

            System.out.println("Connection is established successfully");

        } catch (SQLException exp) {
            exp.printStackTrace();

        } catch (ClassNotFoundException exp) {
            exp.printStackTrace();
        }
        return con;
    }

//    public static void main(String[] args) {
//        new DatabaseConnection().doConnection();
//    }
}
