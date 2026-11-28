import java.sql.*;
import java.util.Scanner;
public class StudentAttendance {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/college";
        Scanner sc = new Scanner(System.in);
        try {
            Connection con = DriverManager.getConnection(url, "root", "root");
            System.out.println("Connected successfully!");
            int choice;
            do {
                System.out.println("\n1.Insert\n2.Display All\n3.Search by ID");
                System.out.println("4.Calculate Percentage\n5.Update Attendance");
                System.out.println("6.Below 75%\n7.Above 90%\n8.Exit");
                System.out.println("Enter choice:");
                choice = sc.nextInt();
                String query;
                PreparedStatement ps;
                ResultSet rs;
                if(choice == 1) {
                    query = "INSERT INTO attendance VALUES(?,?,?,?,?,?)";
                    ps = con.prepareStatement(query);
                    System.out.println("Enter attendance ID, student ID:");
                    ps.setInt(1, sc.nextInt());
                    ps.setInt(2, sc.nextInt());
                    sc.nextLine();
                    System.out.println("Enter student name:");
                    ps.setString(3, sc.nextLine());
                    System.out.println("Enter total and attended classes:");
                    int total = sc.nextInt(), attended = sc.nextInt();
                    if(total <= 0 || attended < 0 || attended > total) {
                        System.out.println("Invalid class details!");
                        ps.close();
                        continue;
                    }
                    ps.setInt(4, total);
                    ps.setInt(5, attended);
                    ps.setDouble(6, attended * 100.0 / total);
                    ps.executeUpdate();
                    System.out.println("Attendance inserted successfully!");
                    ps.close();
                }
                else if(choice == 2 || choice == 6 || choice == 7) {
                    query = "SELECT * FROM attendance";
                    if(choice == 6)
                        query += " WHERE attendance_percentage < 75";
                    else if(choice == 7)
                        query += " WHERE attendance_percentage > 90";
                    ps = con.prepareStatement(query);
                    rs = ps.executeQuery();
                    boolean found = false;
                    while(rs.next()) {
                        found = true;
                        System.out.println("ID: " + rs.getInt("student_id"));
                        System.out.println("Name: " + rs.getString("student_name"));
                        System.out.println("Total: " + rs.getInt("total_classes"));
                        System.out.println("Attended: " + rs.getInt("attended_classes"));
                        System.out.println("Percentage: " + rs.getDouble("attendance_percentage"));
                    }
                    if(!found) System.out.println("No records found!");
                }
                else if(choice == 3 || choice == 4) {
                    System.out.println("Enter student ID:");
                    int id = sc.nextInt();
                    query = "SELECT * FROM attendance WHERE student_id=?";
                    ps = con.prepareStatement(query);
                    ps.setInt(1, id);
                    rs = ps.executeQuery();
                    if(rs.next()) {
                        int total = rs.getInt("total_classes");
                        int attended = rs.getInt("attended_classes");
                        double percentage = attended * 100.0 / total;
                        if(choice == 3) {
                            System.out.println("Name: " + rs.getString("student_name"));
                            System.out.println("Total Classes: " + total);
                            System.out.println("Attended Classes: " + attended);
                        }
                        System.out.println("Attendance Percentage: " + percentage + "%");
                    }
                    else System.out.println("Student not found!");
                }
                else if(choice == 5) {
                    System.out.println("Enter student ID:");
                    int id = sc.nextInt();
                    System.out.println("Present? (1=Yes, 0=No):");
                    int present = sc.nextInt();
                    if(present != 0 && present != 1)
                        System.out.println("Invalid input!");
                    else {
                        query = "UPDATE attendance SET total_classes=total_classes+1, attended_classes=attended_classes+?, attendance_percentage=(attended_classes*100.0)/total_classes WHERE student_id=?";
                        ps = con.prepareStatement(query);
                        ps.setInt(1, present);
                        ps.setInt(2, id);
                        int rows = ps.executeUpdate();
                        System.out.println(rows > 0 ? "Attendance updated!" : "Student not found!");
                        ps.close();
                    }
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