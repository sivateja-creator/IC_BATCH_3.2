import java.util.*;

class Student {
    int sid;
    String sname;
    String sdpt;
    int s1m, s2m, s3m;

    public Student(int sid, String sname, String sdpt, int s1m, int s2m, int s3m) {
        this.sid = sid;
        this.sname = sname;
        this.sdpt = sdpt;
        this.s1m = s1m;
        this.s2m = s2m;
        this.s3m = s3m;
    }

    void result() {
        int total;
        double percentage;

        total = s1m + s2m + s3m;
        percentage = total / 3.0;

        System.out.println("\nStudent ID: " + sid);
        System.out.println("Student Name: " + sname);
        System.out.println("Department: " + sdpt);

        System.out.println("Total Marks: " + total);
        System.out.println("Percentage: " + percentage + "%");

        if (s1m >= 35 && s2m >= 35 && s3m >= 35) {
            System.out.println("Result: PASS");
        } else {
            System.out.println("Result: FAIL");
        }
    }
}

public class StudentAcademicManagement {
    public static void main(String args[]) {

        Student s1 = new Student(3067, "Phani", "AI&DS", 90, 80, 95);
        Student s2 = new Student(3080, "Anil", "AI&DS", 80, 40, 75);
        Student s3 = new Student(3086, "Siva", "AI&DS", 90, 90, 95);

        s1.result();
        s2.result();
        s3.result();
    }
}