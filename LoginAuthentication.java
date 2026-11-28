import java.sql.*;
import java.util.Scanner;
public class LoginAuthentication {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/login_db";
        Scanner sc = new Scanner(System.in);
        try {
            Connection con = DriverManager.getConnection(url, "root", "root");
            System.out.println("Connected successfully!");
            int choice;
            do {
                System.out.println("\n1. Register");
                System.out.println("2. Login");
                System.out.println("3. Exit");
                System.out.println("Enter choice:");
                choice = sc.nextInt();
                PreparedStatement ps;
                ResultSet rs;
                if(choice == 1) {
                    System.out.println("Enter user ID:");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter username:");
                    String name = sc.nextLine();
                    System.out.println("Enter password:");
                    String pass = sc.nextLine();
                    System.out.println("Enter email:");
                    String email = sc.nextLine();
                    String query = "INSERT INTO users VALUES(?,?,?,?)";
                    ps = con.prepareStatement(query);
                    ps.setInt(1, id);
                    ps.setString(2, name);
                    ps.setString(3, pass);
                    ps.setString(4, email);
                    ps.executeUpdate();
                    System.out.println("Registration successful!");
                    ps.close();
                }
                else if(choice == 2) {
                    sc.nextLine();
                    System.out.println("Enter username:");
                    String name = sc.nextLine();
                    System.out.println("Enter password:");
                    String pass = sc.nextLine();
                    String query = "SELECT * FROM users WHERE username=? AND password=?";
                    ps = con.prepareStatement(query);
                    ps.setString(1, name);
                    ps.setString(2, pass);
                    rs = ps.executeQuery();
                    if(rs.next())
                        System.out.println("Login successful"+name);
                    else
                        System.out.println("Invalid username or password!");
                }
                else if(choice == 3) {
                    System.out.println("EXIT");
                }
                else {
                    System.out.println("Invalid choice!");
                }
            } while(choice != 3);
        }
        catch(Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}