package dao;

import model.Order;
import util.DBConnection;

import java.sql.*;

public class OrderDAO {

    // CREATE ORDER
    public void createOrder(Order order) throws SQLException {
        String sql = "INSERT INTO orders (customer_id, order_date, total_amount) VALUES (?, ?, ?)";

        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

        ps.setInt(1, order.getCustomerId());
        ps.setDate(2, new java.sql.Date(order.getOrderDate().getTime()));
        ps.setDouble(3, order.getTotalAmount());

        ps.executeUpdate();

        ResultSet rs = ps.getGeneratedKeys();
        if (rs.next()) {
            System.out.println("🧾 Order created with Order ID: " + rs.getInt(1));
        }

        con.close();
    }

    // ✅ CHECK IF ORDER EXISTS
    public boolean orderExists(int orderId) throws SQLException {
        String sql = "SELECT order_id FROM orders WHERE order_id = ?";

        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, orderId);

        ResultSet rs = ps.executeQuery();
        boolean exists = rs.next();

        con.close();
        return exists;
    }
}
