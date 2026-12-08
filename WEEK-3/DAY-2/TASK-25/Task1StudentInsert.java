import java.sql.*;
import java.util.*;

public class Task1StudentInsert {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Connection con = DBConnection.getConnection("student_db");

        if (con == null) {
            return;
        }

        String sql = "INSERT INTO students (student_name, email, department, marks) VALUES (?, ?, ?, ?)";

        try {
            PreparedStatement ps = con.prepareStatement(sql);

            for (int i = 1; i <= 5; i++) {

                System.out.println("\nEnter Student " + i + " Details");

                System.out.print("Student Name: ");
                String name = sc.nextLine();

                System.out.print("Email: ");
                String email = sc.nextLine();

                System.out.print("Department: ");
                String department = sc.nextLine();

                System.out.print("Marks: ");
                double marks = sc.nextDouble();
                sc.nextLine();

                ps.setString(1, name);
                ps.setString(2, email);
                ps.setString(3, department);
                ps.setDouble(4, marks);

                int rows = ps.executeUpdate();

                if (rows > 0) {
                    System.out.println("Student Inserted Successfully!");
                } else {
                    System.out.println("Student Insertion Failed!");
                }
            }

            ps.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}