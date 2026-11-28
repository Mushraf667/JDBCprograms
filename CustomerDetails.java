import java.sql.*;
import java.util.Scanner;
public class CustomerDetails {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/customer_db";
        Scanner sc = new Scanner(System.in);
        try {
            Connection con = DriverManager.getConnection(url, "root", "root");
            System.out.println("Connected successfully!");
            int choice;
            do {
                System.out.println("\n1. Search Customer\n2. Update Customer\n3. Exit");
                System.out.println("Enter choice:");
                choice = sc.nextInt();
                PreparedStatement ps;
                ResultSet rs;
                if(choice == 1 || choice == 2) {
                    System.out.println("Enter customer ID:");
                    int id = sc.nextInt();
                    String query = "SELECT * FROM customers WHERE customer_id=?";
                    ps = con.prepareStatement(query);
                    ps.setInt(1, id);
                    rs = ps.executeQuery();
                    if(rs.next()) {
                        System.out.println("Customer ID: " + rs.getInt("customer_id"));
                        System.out.println("Name: " + rs.getString("customer_name"));
                        System.out.println("Email: " + rs.getString("email"));
                        System.out.println("Phone: " + rs.getString("phone"));
                        if(choice == 2) {
                            sc.nextLine();
                            System.out.println("Enter new email:");
                            String email = sc.nextLine();
                            System.out.println("Enter new phone:");
                            String phone = sc.nextLine();
                            query = "UPDATE customers SET email=?, phone=? WHERE customer_id=?";
                            ps = con.prepareStatement(query);
                            ps.setString(1, email);
                            ps.setString(2, phone);
                            ps.setInt(3, id);
                            int rows = ps.executeUpdate();
                            if(rows > 0)
                                System.out.println("Details updated successfully!");
                            ps.close();
                            query = "SELECT * FROM customers WHERE customer_id=?";
                            ps = con.prepareStatement(query);
                            ps.setInt(1, id);
                            rs = ps.executeQuery();
                            if(rs.next()) {
                                System.out.println("\nUpdated Details:");
                                System.out.println("Name: " + rs.getString("customer_name"));
                                System.out.println("Email: " + rs.getString("email"));
                                System.out.println("Phone: " + rs.getString("phone"));
                            }
                        }
                    }
                    else {
                        System.out.println("Customer not found!");
                    }
                }
                else if(choice == 3)
                    System.out.println("Exit");
                else
                    System.out.println("Invalid choice!");
            } while(choice != 3);
        }
        catch(Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
