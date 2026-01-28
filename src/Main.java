import dao.CustomerDAO;
import dao.OrderDAO;
import dao.TransactionDAO;
import model.Customer;
import model.Order;
import model.Transaction;
import service.ReportService;

import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        CustomerDAO customerDAO = new CustomerDAO();
        OrderDAO orderDAO = new OrderDAO();
        TransactionDAO transactionDAO = new TransactionDAO();
        ReportService reportService = new ReportService();

        while (true) {
            System.out.println("\n===== SALES MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Customer");
            System.out.println("2. Create Order");
            System.out.println("3. Make Payment");
            System.out.println("4. View Customers");
            System.out.println("5. Generate Sales Report");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            try {
                switch (choice) {

                    case 1: // Add Customer
                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Email: ");
                        String email = sc.nextLine();

                        System.out.print("Enter Phone: ");
                        String phone = sc.nextLine();

                        Customer customer = new Customer(name, email, phone);
                        customerDAO.addCustomer(customer);

                        System.out.println("✅ Customer added successfully!");
                        break;

                    case 2: // Create Order
                        System.out.print("Enter Customer ID: ");
                        int custId = sc.nextInt();

                        System.out.print("Enter Total Amount: ");
                        double totalAmount = sc.nextDouble();

                        Order order = new Order(custId, new Date(), totalAmount);
                        orderDAO.createOrder(order);

                        System.out.println("✅ Order created successfully!");
                        break;

                    case 3:
                        System.out.print("Order ID: ");
                        int orderId = sc.nextInt();
                        sc.nextLine();

                        if (!orderDAO.orderExists(orderId)) {
                            System.out.println("❌ Order does not exist. Payment cancelled.");
                            break;
                        }

                        System.out.print("Payment Mode (Cash/Card/UPI): ");
                        String mode = sc.nextLine();

                        System.out.print("Amount: ");
                        double payAmount = sc.nextDouble();

                        Transaction tx = new Transaction(orderId, mode, payAmount, new Date());
                        transactionDAO.makePayment(tx);

                        System.out.println("✅ Payment successful!");
                        break;

                    case 4: // View Customers
                        List<Customer> customers = customerDAO.getAllCustomers();

                        System.out.println("\nID | Name | Email | Phone");
                        for (Customer c : customers) {
                            System.out.println(
                                    c.getCustomerId() + " | " +
                                            c.getName() + " | " +
                                            c.getEmail() + " | " +
                                            c.getPhone()
                            );
                        }
                        break;

                    case 5: // Sales Report
                        reportService.generateSalesReport();
                        break;

                    case 6: // Exit
                        System.out.println("👋 Exiting application...");
                        sc.close();
                        System.exit(0);
                        break;

                    default:
                        System.out.println("❌ Invalid choice. Try again!");
                }

            } catch (Exception e) {
                System.out.println("⚠️ Error: " + e.getMessage());
            }
        }
    }
}


