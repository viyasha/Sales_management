package dao;

import model.Transaction;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class TransactionDAO {

    public void makePayment(Transaction tx) throws Exception {
        String sql = "INSERT INTO transactions(order_id, payment_mode, amount, transaction_date) VALUES (?, ?, ?, ?)";
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, tx.getOrderId());
        ps.setString(2, tx.getPaymentMode());
        ps.setDouble(3, tx.getAmount());
        ps.setDate(4, new java.sql.Date(tx.getTransactionDate().getTime()));

        ps.executeUpdate();
        con.close();
    }
}
