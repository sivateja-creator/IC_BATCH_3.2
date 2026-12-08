import java.sql.*;

public class Task12StudentAnalysis {

    public static void main(String[] args) {

        Connection con = DBConnection.getConnection("student_db");

        if (con == null)
            return;

        try {

            Statement st = con.createStatement();

            System.out.println("\n===== STUDENT PERFORMANCE ANALYSIS =====");

            // 1. Total Students

            String sql = "SELECT COUNT(*) AS total FROM students";

            ResultSet rs = st.executeQuery(sql);

            if (rs.next()) {
                System.out.println("\nTotal Students: " + rs.getInt("total"));
            }

            rs.close();

            // 2. Average Marks

            sql = "SELECT AVG(marks) AS average FROM students";

            rs = st.executeQuery(sql);

            if (rs.next()) {
                System.out.println("Average Marks: " + rs.getDouble("average"));
            }

            rs.close();

            // 3. Highest and Lowest Marks

            sql = "SELECT MAX(marks) AS highest, MIN(marks) AS lowest FROM students";

            rs = st.executeQuery(sql);

            if (rs.next()) {
                System.out.println("Highest Marks: " + rs.getDouble("highest"));
                System.out.println("Lowest Marks: " + rs.getDouble("lowest"));
            }

            rs.close();

            // 4. Students Above Average

            sql = "SELECT * FROM students WHERE marks > (SELECT AVG(marks) FROM students)";

            rs = st.executeQuery(sql);

            System.out.println("\n===== STUDENTS ABOVE AVERAGE =====");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("student_id") + " | " +
                                rs.getString("student_name") + " | " +
                                rs.getString("department") + " | " +
                                rs.getDouble("marks"));
            }

            rs.close();

            // 5. Department-wise Student Count

            sql = "SELECT department, COUNT(*) AS total FROM students GROUP BY department";

            rs = st.executeQuery(sql);

            System.out.println("\n===== DEPARTMENT-WISE STUDENT COUNT =====");

            while (rs.next()) {
                System.out.println(
                        rs.getString("department") +
                                " : " + rs.getInt("total"));
            }

            rs.close();

            // 6. Department-wise Average Marks

            sql = "SELECT department, AVG(marks) AS average FROM students GROUP BY department";

            rs = st.executeQuery(sql);

            System.out.println("\n===== DEPARTMENT-WISE AVERAGE MARKS =====");

            while (rs.next()) {
                System.out.println(
                        rs.getString("department") +
                                " : " + rs.getDouble("average"));
            }

            rs.close();
            st.close();
            con.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}