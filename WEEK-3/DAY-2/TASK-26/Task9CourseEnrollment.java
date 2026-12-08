import java.sql.*;
import java.util.*;

public class Task9CourseEnrollment {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Connection con = DBConnection.getConnection("course_db");

        if (con == null)
            return;

        int choice;

        try {
            do {
                System.out.println("\n===== COURSE ENROLLMENT MANAGEMENT =====");
                System.out.println("1. Add Enrollment");
                System.out.println("2. Display All Enrollments");
                System.out.println("3. Search by Email");
                System.out.println("4. Update Amount Paid");
                System.out.println("5. Delete Enrollment");
                System.out.println("6. Display Pending Fees");
                System.out.println("7. Exit");

                System.out.print("Enter Choice: ");
                choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    case 1:
                        System.out.print("Student Name: ");
                        String name = sc.nextLine();

                        System.out.print("Email: ");
                        String email = sc.nextLine();

                        System.out.print("Course Name: ");
                        String course = sc.nextLine();

                        System.out.print("Course Fee: ");
                        double fee = sc.nextDouble();

                        System.out.print("Amount Paid: ");
                        double paid = sc.nextDouble();

                        if (fee < 0 || paid < 0 || paid > fee) {
                            System.out.println("Invalid Fee Details!");
                            break;
                        }

                        String status = paid == fee ? "Completed" : "Pending";

                        String sql = "INSERT INTO enrollments(student_name,email,course_name,course_fee,amount_paid,status) VALUES(?,?,?,?,?,?)";

                        PreparedStatement ps = con.prepareStatement(sql);

                        ps.setString(1, name);
                        ps.setString(2, email);
                        ps.setString(3, course);
                        ps.setDouble(4, fee);
                        ps.setDouble(5, paid);
                        ps.setString(6, status);

                        ps.executeUpdate();

                        System.out.println("Enrollment Added Successfully!");

                        ps.close();
                        break;

                    case 2:
                        displayEnrollments(con, false);
                        break;

                    case 3:
                        System.out.print("Enter Student Email: ");
                        email = sc.nextLine();

                        ps = con.prepareStatement(
                                "SELECT * FROM enrollments WHERE email=?");

                        ps.setString(1, email);

                        ResultSet rs = ps.executeQuery();

                        boolean found = false;

                        while (rs.next()) {
                            found = true;
                            showEnrollment(rs);
                        }

                        if (!found) {
                            System.out.println("Enrollment Not Found!");
                        }

                        rs.close();
                        ps.close();
                        break;

                    case 4:
                        System.out.print("Enter Enrollment ID: ");
                        int id = sc.nextInt();

                        System.out.print("Enter New Amount Paid: ");
                        paid = sc.nextDouble();

                        ps = con.prepareStatement(
                                "UPDATE enrollments SET amount_paid=?, status=CASE WHEN ? >= course_fee THEN 'Completed' ELSE 'Pending' END WHERE enrollment_id=? AND ? >= 0 AND ? <= course_fee");

                        ps.setDouble(1, paid);
                        ps.setDouble(2, paid);
                        ps.setInt(3, id);
                        ps.setDouble(4, paid);
                        ps.setDouble(5, paid);

                        int rows = ps.executeUpdate();

                        System.out.println(rows > 0 ? "Payment Updated Successfully!"
                                : "Invalid Payment or Enrollment Not Found!");

                        ps.close();
                        break;

                    case 5:
                        System.out.print("Enter Enrollment ID: ");
                        id = sc.nextInt();

                        ps = con.prepareStatement(
                                "DELETE FROM enrollments WHERE enrollment_id=?");

                        ps.setInt(1, id);

                        rows = ps.executeUpdate();

                        System.out.println(rows > 0 ? "Enrollment Deleted Successfully!" : "Enrollment Not Found!");

                        ps.close();
                        break;

                    case 6:
                        displayEnrollments(con, true);
                        break;

                    case 7:
                        System.out.println("Course Enrollment System Closed!");
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }

            } while (choice != 7);

            con.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }

    static void displayEnrollments(Connection con, boolean pending) throws Exception {

        String sql = pending ? "SELECT * FROM enrollments WHERE amount_paid < course_fee" : "SELECT * FROM enrollments";

        Statement st = con.createStatement();

        ResultSet rs = st.executeQuery(sql);

        boolean found = false;

        System.out.println("\n===== ENROLLMENT RECORDS =====");

        while (rs.next()) {
            found = true;
            showEnrollment(rs);
        }

        if (!found) {
            System.out.println("No Enrollment Records Found!");
        }

        rs.close();
        st.close();
    }

    static void showEnrollment(ResultSet rs) throws Exception {

        System.out.println("--------------------");
        System.out.println("Enrollment ID: " + rs.getInt("enrollment_id"));
        System.out.println("Student: " + rs.getString("student_name"));
        System.out.println("Email: " + rs.getString("email"));
        System.out.println("Course: " + rs.getString("course_name"));
        System.out.println("Course Fee: " + rs.getDouble("course_fee"));
        System.out.println("Amount Paid: " + rs.getDouble("amount_paid"));
        System.out.println("Status: " + rs.getString("status"));
    }
}