package sql_injection.util;
import java.sql.*;
import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/sqli_lab?allowMultiQueries=true";
    private static final String USER = "root";
    private static final String PASS = "28092004";

    static {
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Mysql Driver Not Found", e);
        }
    }
    public static Connection getConnection() throws Exception {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
