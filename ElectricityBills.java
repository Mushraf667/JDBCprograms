import java.sql.*;
import java.util.Scanner;
public class ElectricityBills {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/electricity";
        String username = "root", password = "root";
        Scanner sc = new Scanner(System.in);
        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("Connected successfully!");
            int choice;
            do {
                System.out.println("\n1.Insert Bill\n2.Display All Bills");
                System.out.println("3.Search Bill\n4.Display Unpaid Bills");
                System.out.println("5.Customers Above 200 Units");
                System.out.println("6.Update Payment\n7.Total Unpaid Amount");
                System.out.println("8.Exit");
                System.out.println("Enter choice:");
                choice = sc.nextInt();
                String query = "";
                PreparedStatement ps;
                ResultSet rs;
                if(choice == 1) {
                    query = "INSERT INTO electricity_bills VALUES(?,?,?,?,?)";
                    ps = con.prepareStatement(query);
                    System.out.println("Enter bill ID:");
                    ps.setInt(1, sc.nextInt());
                    sc.nextLine();
                    System.out.println("Enter customer name:");
                    ps.setString(2, sc.nextLine());
                    System.out.println("Enter units:");
                    ps.setInt(3, sc.nextInt());
                    System.out.println("Enter amount:");
                    ps.setDouble(4, sc.nextDouble());
                    sc.nextLine();
                    System.out.println("Enter status (Paid/Unpaid):");
                    ps.setString(5, sc.nextLine());
                    ps.executeUpdate();
                    System.out.println("Bill inserted successfully!");
                    ps.close();
                }
                else if(choice == 2 || choice == 4 || choice == 5) {
                    if(choice == 2)
                        query = "SELECT * FROM electricity_bills";
                    else if(choice == 4)
                        query = "SELECT * FROM electricity_bills WHERE payment_status='Unpaid'";
                    else
                        query = "SELECT * FROM electricity_bills WHERE units_consumed>200";
                    ps = con.prepareStatement(query);
                    rs = ps.executeQuery();
                    while(rs.next()) {
                        System.out.println("Bill ID: " + rs.getInt("bill_id"));
                        System.out.println("Name: " + rs.getString("customer_name"));
                        System.out.println("Units: " + rs.getInt("units_consumed"));
                        System.out.println("Amount: " + rs.getDouble("amount"));
                        System.out.println("Status: " + rs.getString("payment_status"));
                    }
                }
                else if(choice == 3) {
                    query = "SELECT * FROM electricity_bills WHERE bill_id=?";
                    ps = con.prepareStatement(query);
                    System.out.println("Enter bill ID:");
                    ps.setInt(1, sc.nextInt());
                    rs = ps.executeQuery();
                    if(rs.next()) {
                        System.out.println("Name: " + rs.getString("customer_name"));
                        System.out.println("Units: " + rs.getInt("units_consumed"));
                        System.out.println("Amount: " + rs.getDouble("amount"));
                        System.out.println("Status: " + rs.getString("payment_status"));
                    }
                    else
                        System.out.println("Bill not found!");
                }
                else if(choice == 6) {
                    query = "UPDATE electricity_bills SET payment_status='Paid' WHERE bill_id=?";
                    ps = con.prepareStatement(query);
                    System.out.println("Enter bill ID:");
                    ps.setInt(1, sc.nextInt());
                    int rows = ps.executeUpdate();
                    System.out.println(rows > 0 ? "Payment updated!" : "Bill not found!");
                    ps.close();
                }
                else if(choice == 7) {
                    query = "SELECT SUM(amount) AS total FROM electricity_bills WHERE payment_status='Unpaid'";
                    ps = con.prepareStatement(query);
                    rs = ps.executeQuery();
                    if(rs.next())
                        System.out.println("Total unpaid amount: " + rs.getDouble("total"));
                }
                else if(choice == 8)
                    System.out.println("Thank you! Exiting...");
                else
                    System.out.println("Invalid choice!");

            } while(choice != 8);
        }
        catch(Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}