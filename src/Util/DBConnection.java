package Util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static final String URL = "jdbc:postgresql://localhost:5432/student_management";
    private static final String USER = "scovia";
    private static final String PASSWORD = "rusaro123";

    public static Connection getConnection() {
        try {
            Class.forName("org.postgresql.Driver");
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public static void main(String[] args) {
        Connection conn = getConnection();
        if(conn != null){
            System.out.println("Connected successfully!");
        } else {
            System.out.println("Connection failed!");
        }
    }
}