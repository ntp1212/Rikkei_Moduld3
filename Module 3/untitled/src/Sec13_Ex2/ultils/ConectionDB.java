package Sec13_Ex2.ultils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConectionDB {
    public static final String DRIVER = "com.mysql.cj.jdbc.Driver";
    public static final String URL = "jdbc:mysql://localhost:3306/Java_Sec13_Ex1?createDatabaseIFNOtExist=true";
    public static final String USERNAME = "root";
    public static final String PASSWORD = "123456";
    public static Connection openConect () {
        try {
            Class.forName(DRIVER);
            Connection conn = DriverManager.getConnection(URL,USERNAME,PASSWORD);
            return conn;
        } catch (ClassNotFoundException e) {
            System.err.println("Khong tim thay driver");
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    public static void closeConect(Connection conn) {
        if(conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
    }

}
