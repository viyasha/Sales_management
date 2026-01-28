import util.DBConnection;
import java.sql.Connection;

public class sample{
    public static void main(String[] args) {
        try {
            Connection con = DBConnection.getConnection();
            System.out.println("Connected successfully");

            // Always close connection
            con.close();
            System.out.println("Connection closed");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
