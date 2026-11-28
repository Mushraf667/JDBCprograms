import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;
class StudentsRecord
{
    public static void main(String[] args)
    {
        String url="jdbc:mysql://localhost:3306/records";
        String username="root";
        String password="root";

        Scanner sc=new Scanner(System.in);
        try {
            Connection con=DriverManager.getConnection(url,username,password);
            System.out.println("Connected successfully");
            System.out.println("Enter student id to delete:");
            int id=sc.nextInt();
            String query="delete from students where id=?";
            PreparedStatement ps=con.prepareStatement(query);
            ps.setInt(1,id);
            
            System.out.println("No record deleted!!!!!");

            ps.executeUpdate();
        } catch (Exception e) {
            System.out.println("Failed to connect!!!!!");
        }
    }
}