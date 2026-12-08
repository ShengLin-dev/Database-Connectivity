package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    // Chuỗi kết nối chuẩn của UCanAccess trỏ tới file ở thư mục gốc
    private static final String URL = "jdbc:ucanaccess://test.accdb";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL);
    }
}