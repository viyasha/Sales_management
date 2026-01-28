package service;

import util.DBConnection;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class ReportService {

    public void generateSalesReport() {
        String sql = "SELECT c.name, SUM(o.total_amount) as total_sales " +
                "FROM customers c " +
                "JOIN orders o ON c.customer_id = o.customer_id " +
                "GROUP BY c.name";

        try (Connection con = DBConnection.getConnection();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("Customer Name | Total Sales");
            while (rs.next()) {
                System.out.println(rs.getString("name") + " | " + rs.getDouble("total_sales"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
