package dao;

import db.DatabaseConnection;
import model.Custom;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class CustomDAO {
    public List<Custom> getAllCustomers() {
        List<Custom> list = new ArrayList<>();
        String sql = "SELECT id, cusname, address, tel, fax FROM Custom";

        // Use try-with-resources to automatic connection after run
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Custom c = new Custom(
                    rs.getString("id"),
                    rs.getString("cusname"),
                    rs.getString("address"),
                    rs.getString("tel"),
                    rs.getString("fax")
                );
                list.add(c);
            }
        } catch (SQLException e) {
            System.err.println("Error Database connection: " + e.getMessage());
        }
        return list;
    }
}
