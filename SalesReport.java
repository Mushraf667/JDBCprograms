import java.sql.*;
import java.util.Scanner;
public class SalesReport {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/sales";
        Scanner sc = new Scanner(System.in);
        try {
            Connection con = DriverManager.getConnection(url, "root", "root");
            System.out.println("Connected successfully!");
            int choice;
            do {
                System.out.println("\n1.Display All Sales");
                System.out.println("2.Total Revenue");
                System.out.println("3.Average Sales");
                System.out.println("4.Highest Sales");
                System.out.println("5.Lowest Sales");
                System.out.println("6.Total Transactions");
                System.out.println("7.Search Sales by Date");
                System.out.println("8.Exit");
                System.out.println("Enter choice:");
                choice = sc.nextInt();
                String query;
                PreparedStatement ps;
                ResultSet rs;
                if(choice == 1) {
                    query = "SELECT * FROM sales";
                    ps = con.prepareStatement(query);
                    rs = ps.executeQuery();
                    while(rs.next()) {
                        System.out.println("Sale ID: " + rs.getInt("sale_id"));
                        System.out.println("Customer: " + rs.getString("customer_name"));
                        System.out.println("Amount: " + rs.getDouble("sale_amount"));
                        System.out.println("Date: " + rs.getDate("sale_date"));
                    }
                }
                else if(choice >= 2 && choice <= 6) {
                    if(choice == 2)
                        query = "SELECT SUM(sale_amount) AS result FROM sales";
                    else if(choice == 3)
                        query = "SELECT AVG(sale_amount) AS result FROM sales";
                    else if(choice == 4)
                        query = "SELECT MAX(sale_amount) AS result FROM sales";
                    else if(choice == 5)
                        query = "SELECT MIN(sale_amount) AS result FROM sales";
                    else
                        query = "SELECT COUNT(*) AS result FROM sales";
                    ps = con.prepareStatement(query);
                    rs = ps.executeQuery();
                    if(rs.next()) {
                        if(choice == 2)
                            System.out.println("Total Revenue: " + rs.getDouble("result"));
                        else if(choice == 3)
                            System.out.println("Average Sales: " + rs.getDouble("result"));
                        else if(choice == 4)
                            System.out.println("Highest Sales: " + rs.getDouble("result"));
                        else if(choice == 5)
                            System.out.println("Lowest Sales: " + rs.getDouble("result"));
                        else
                            System.out.println("Total Transactions: " + rs.getInt("result"));
                    }
                }
                else if(choice == 7) {
                    sc.nextLine();
                    System.out.println("Enter date (YYYY-MM-DD):");
                    String date = sc.nextLine();
                    query = "SELECT * FROM sales WHERE sale_date=?";
                    ps = con.prepareStatement(query);
                    ps.setDate(1, Date.valueOf(date));
                    rs = ps.executeQuery();
                    boolean found = false;
                    while(rs.next()) {
                        found = true;
                        System.out.println("Sale ID: " + rs.getInt("sale_id"));
                        System.out.println("Customer: " + rs.getString("customer_name"));
                        System.out.println("Amount: " + rs.getDouble("sale_amount"));
                        System.out.println("Date: " + rs.getDate("sale_date"));
                    }
                    if(!found)
                        System.out.println("No sales found");
                }
                else if(choice == 8)
                    System.out.println("Exit");
                else
                    System.out.println("Invalid choice!");

            } while(choice != 8);
        }
        catch(Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}