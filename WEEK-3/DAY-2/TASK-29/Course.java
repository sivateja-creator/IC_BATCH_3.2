import java.math.BigDecimal;

public class Course {

    private int courseId;
    private String courseName;
    private BigDecimal courseFee;
    private int duration;

    public Course(int courseId, String courseName, BigDecimal courseFee, int duration) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.courseFee = courseFee;
        this.duration = duration;
    }

    public Course(String courseName, BigDecimal courseFee, int duration) {
        this.courseName = courseName;
        this.courseFee = courseFee;
        this.duration = duration;
    }

    public int getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public BigDecimal getCourseFee() {
        return courseFee;
    }

    public int getDuration() {
        return duration;
    }

    public void display() {
        System.out.println("----------------------------");
        System.out.println("Course ID: " + courseId);
        System.out.println("Course Name: " + courseName);
        System.out.println("Course Fee: " + courseFee);
        System.out.println("Duration: " + duration + " Months");
    }
}