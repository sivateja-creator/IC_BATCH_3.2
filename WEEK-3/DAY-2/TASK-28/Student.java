public class Student {

    private int studentId;
    private String studentName;
    private String email;
    private String department;
    private double marks;

    public Student(int studentId, String studentName, String email, String department, double marks) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.email = email;
        this.department = department;
        this.marks = marks;
    }

    public Student(String studentName, String email, String department, double marks) {
        this.studentName = studentName;
        this.email = email;
        this.department = department;
        this.marks = marks;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getEmail() {
        return email;
    }

    public String getDepartment() {
        return department;
    }

    public double getMarks() {
        return marks;
    }

    public void display() {
        System.out.println("--------------------");
        System.out.println("ID: " + studentId);
        System.out.println("Name: " + studentName);
        System.out.println("Email: " + email);
        System.out.println("Department: " + department);
        System.out.println("Marks: " + marks);
    }
}