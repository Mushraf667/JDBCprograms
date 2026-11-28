import java.sql.*;
import java.util.Scanner;
public class EmployeeReport {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/company";
        String username = "root";
        String password = "root";
        Scanner sc = new Scanner(System.in);
        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("Connected successfully!");
            int choice;
            do {
                System.out.println("1 Display Employees by Department");
                System.out.println("2 Count Employees in Each Department");
                System.out.println("3 Calculate Average Salary");
                System.out.println("4 Display Employees Above Department Average");
                System.out.println("5 Exit");
                System.out.println("Enter your choice:");
                choice = sc.nextInt();
                String query;
                PreparedStatement ps;
                ResultSet rs;
                if(choice == 1) {
                    sc.nextLine();
                    System.out.println("Enter department name:");
                    String dept = sc.nextLine();
                    query = "SELECT * FROM employees WHERE department=?";
                    ps = con.prepareStatement(query);
                    ps.setString(1, dept);
                    rs = ps.executeQuery();
                    boolean found = false;
                    while(rs.next()) {
                        found = true;
                        System.out.println("ID: " + rs.getInt("emp_id"));
                        System.out.println("Name: " + rs.getString("emp_name"));
                        System.out.println("Department: " + rs.getString("department"));
                        System.out.println("Salary: " + rs.getDouble("salary"));
                    }
                    if(!found)
                        System.out.println("No employees found!");
                }

                else if(choice == 2) {
                    query = "SELECT department, COUNT(*) AS total FROM employees GROUP BY department";
                    ps = con.prepareStatement(query);
                    rs = ps.executeQuery();
                    while(rs.next()) {
                        System.out.println("Department: " + rs.getString("department"));
                        System.out.println("Employee Count: " + rs.getInt("total"));
                    }
                }
                else if(choice == 3) {
                    query = "SELECT AVG(salary) AS average FROM employees";
                    ps = con.prepareStatement(query);
                    rs = ps.executeQuery();
                    if(rs.next()) {
                        System.out.println("Average Salary: " + rs.getDouble("average"));
                    }
                }
                else if(choice == 4) {
                    query = "SELECT e.* FROM employees e WHERE e.salary > (SELECT AVG(salary) FROM employees WHERE department=e.department)";
                    ps = con.prepareStatement(query);
                    rs = ps.executeQuery();
                    while(rs.next()) {
                        System.out.println("Name: " + rs.getString("emp_name"));
                        System.out.println("Department: " + rs.getString("department"));
                        System.out.println("Salary: " + rs.getDouble("salary"));
                    }
                }
                else if(choice == 5) {
                    System.out.println("Thank you");
                }
                else {
                    System.out.println("Invalid choice!");
                }
            } while(choice != 5);
        }
        catch(Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}