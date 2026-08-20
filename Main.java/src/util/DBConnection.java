package util;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;


public class DBConnection {
    public static Connection getConnection(){
        Properties properties =new Properties();

        try{
            FileInputStream file = new FileInputStream("src/config/db.properties");
            properties.load(file);

            String url =properties.getProperty("db.url");
            String username=properties.getProperty("db.username");
            String password=properties.getProperty("db.password");

            Connection con=DriverManager.getConnection(url,username,password);
            System.out.println("Connected");
            return con;
        } catch (IOException | SQLException e) {
            System.out.println(e);
            return null;
        }
    }
}
