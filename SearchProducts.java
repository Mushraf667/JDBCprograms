import java.sql.*;
import java.util.Scanner;
public class SearchProducts {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/shop";
        String username = "root";
        String password = "root";
        Scanner sc = new Scanner(System.in);
        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("Connected successfully!");
            System.out.println("Enter minimum price:");
            double min = sc.nextDouble();
            System.out.println("Enter maximum price:");
            double max = sc.nextDouble();
            String query = "SELECT * FROM products WHERE price BETWEEN ? AND ?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setDouble(1, min);
            ps.setDouble(2, max);
            ResultSet rs = ps.executeQuery();
            boolean found = false;
            System.out.println("Products within your budget:");
            while(rs.next()) {
                found = true;
                System.out.println("Product Name:"+rs.getString("product_name"));
                System.out.println("Price:"+rs.getDouble("price"));
            }
            if(!found) {
                System.out.println("No products available");
            }
        }
        catch(Exception e) {
            System.out.println("Error:"+e.getMessage());
        }
    }
}