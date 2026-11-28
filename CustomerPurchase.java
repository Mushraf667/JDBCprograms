import java.sql.*;
import java.util.Scanner;
public class CustomerPurchase {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/shopping";
        Scanner sc = new Scanner(System.in);
        try {
            Connection con = DriverManager.getConnection(url, "root", "root");
            System.out.println("Connected successfully!");
            int choice;
            do {
                System.out.println("\n1.Customer Purchase Details");
                System.out.println("2.Display Product and Amount");
                System.out.println("3.Display All Customers");
                System.out.println("4.Count Orders for Each Customer");
                System.out.println("5.Exit");
                System.out.println("Enter choice:");
                choice = sc.nextInt();
                String query;
                PreparedStatement ps;
                ResultSet rs;
                if(choice == 1) {
                    query = "SELECT c.customer_name,p.product_name,o.quantity,o.total_amount FROM customers c INNER JOIN orders o ON c.customer_id=o.customer_id INNER JOIN products p ON o.product_id=p.product_id";
                    ps = con.prepareStatement(query);
                    rs = ps.executeQuery();

                    while(rs.next()) {
                        System.out.println("Customer: " + rs.getString("customer_name"));
                        System.out.println("Product: " + rs.getString("product_name"));
                        System.out.println("Quantity: " + rs.getInt("quantity"));
                        System.out.println("Total Amount: " + rs.getDouble("total_amount"));
                    }
                }
                else if(choice == 2) {
                    query = "SELECT p.product_name,o.quantity,o.total_amount FROM products p INNER JOIN orders o ON p.product_id=o.product_id";
                    ps = con.prepareStatement(query);
                    rs = ps.executeQuery();
                    while(rs.next()) {
                        System.out.println("Product: " + rs.getString("product_name"));
                        System.out.println("Quantity: " + rs.getInt("quantity"));
                        System.out.println("Total Amount: " + rs.getDouble("total_amount"));
                    }
                }
                else if(choice == 3) {
                    query = "SELECT c.customer_id,c.customer_name,o.order_id FROM customers c LEFT JOIN orders o ON c.customer_id=o.customer_id";
                    ps = con.prepareStatement(query);
                    rs = ps.executeQuery();
                    while(rs.next()) {
                        System.out.println("Customer ID: " + rs.getInt("customer_id"));
                        System.out.println("Name: " + rs.getString("customer_name"));
                        System.out.println("Order ID: " + rs.getObject("order_id"));
                    }
                }
                else if(choice == 4) {
                    query = "SELECT c.customer_name,COUNT(o.order_id) AS total FROM customers c LEFT JOIN orders o ON c.customer_id=o.customer_id GROUP BY c.customer_id,c.customer_name";
                    ps = con.prepareStatement(query);
                    rs = ps.executeQuery();
                    while(rs.next()) {
                        System.out.println("Customer: " + rs.getString("customer_name"));
                        System.out.println("Total Orders: " + rs.getInt("total"));
                    }
                }
                else if(choice == 5)
                    System.out.println("Thank you! Exiting...");
                else
                    System.out.println("Invalid choice!");
            } while(choice != 5);
        }
        catch(Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}