import java.sql.*;
import java.util.Scanner;

public class StudentDAO {

    Scanner sc = new Scanner(System.in);

    public void addStudent() {

        try {
            Connection con = DBConnection.getConnection();

            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Age: ");
            int age = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Department: ");
            String department = sc.nextLine();

            System.out.print("Enter Marks: ");
            double marks = sc.nextDouble();

            String sql = "INSERT INTO students VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setInt(3, age);
            ps.setString(4, department);
            ps.setDouble(5, marks);

            int rows = ps.executeUpdate();

            System.out.println(rows + " Student Added Successfully");

            con.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void viewStudents() {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM students";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                System.out.println("Student ID: " + rs.getInt("student_id"));
                System.out.println("Name: " + rs.getString("student_name"));
                System.out.println("Age: " + rs.getInt("age"));
                System.out.println("Department: " + rs.getString("department"));
                System.out.println("Marks: " + rs.getDouble("marks"));
                System.out.println("-------------------------");
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void updateStudent() {

        try {
            Connection con = DBConnection.getConnection();

            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();

            System.out.print("Enter New Marks: ");
            double marks = sc.nextDouble();

            String sql = "UPDATE students SET marks = ? WHERE student_id = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setDouble(1, marks);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student Updated Successfully");
            } else {
                System.out.println("Student Not Found");
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void deleteStudent() {

        try {
            Connection con = DBConnection.getConnection();

            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();

            String sql = "DELETE FROM students WHERE student_id = ?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Student Deleted Successfully");
            } else {
                System.out.println("Student Not Found");
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}