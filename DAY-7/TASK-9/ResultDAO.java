import java.sql.*;

public class ResultDAO implements ResultOperations {

    @Override
    public void insertResult(StudentResult student) throws Exception {
        String query = "INSERT INTO exam_results VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, student.getResultId());
            ps.setInt(2, student.getStudentId());
            ps.setString(3, student.getStudentName());
            ps.setString(4, student.getSubject());
            ps.setInt(5, student.getMarks());
            ps.setString(6, student.getResult());

            ps.executeUpdate();
            System.out.println("Examination result inserted successfully!");
        }
    }

    @Override
    public void retrieveResults(int studentId) throws Exception {
        String query = "SELECT * FROM exam_results WHERE studentId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, studentId);

            try (ResultSet rs = ps.executeQuery()) {
                boolean found = false;

                while (rs.next()) {
                    displayResult(rs);
                    found = true;
                }

                if (!found) {
                    System.out.println("No results found!");
                }
            }
        }
    }

    @Override
    public void updateMarks(int resultId, int marks) throws Exception {
        String query = "UPDATE exam_results SET marks = ?, result = ? WHERE resultId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, marks);
            ps.setString(2, marks >= 35 ? "Pass" : "Fail");
            ps.setInt(3, resultId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                System.out.println("Marks updated successfully!");
            } else {
                System.out.println("Result ID not found!");
            }
        }
    }

    @Override
    public void displayAbove80() throws Exception {
        String query = "SELECT * FROM exam_results WHERE marks > 80";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            boolean found = false;

            while (rs.next()) {
                displayResult(rs);
                found = true;
            }

            if (!found) {
                System.out.println("No students scored above 80!");
            }
        }
    }

    @Override
    public void calculateAverageMarks() throws Exception {
        String query = "SELECT AVG(marks) AS averageMarks FROM exam_results";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            if (rs.next()) {
                System.out.println("Average Marks: " + rs.getDouble("averageMarks"));
            }
        }
    }

    @Override
    public void displayHighestMarks() throws Exception {
        String query = "SELECT MAX(marks) AS highestMarks FROM exam_results";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            if (rs.next()) {
                System.out.println("Highest Marks: " + rs.getInt("highestMarks"));
            }
        }
    }

    private void displayResult(ResultSet rs) throws Exception {
        System.out.println("\nResult ID: " + rs.getInt("resultId"));
        System.out.println("Student ID: " + rs.getInt("studentId"));
        System.out.println("Student Name: " + rs.getString("studentName"));
        System.out.println("Subject: " + rs.getString("subject"));
        System.out.println("Marks: " + rs.getInt("marks"));
        System.out.println("Result: " + rs.getString("result"));
        System.out.println("---------------------------");
    }
}