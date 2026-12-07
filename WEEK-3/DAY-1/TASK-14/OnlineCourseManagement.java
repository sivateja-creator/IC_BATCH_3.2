import java.util.Scanner;

class Course {

    int courseId;
    String courseName;
    double courseFee;

    Course(int courseId, String courseName, double courseFee) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.courseFee = courseFee;
    }

    double calculateFinalFee() {
        return courseFee;
    }

    void displayDetails() {
        System.out.println("Course ID: " + courseId);
        System.out.println("Course Name: " + courseName);
        System.out.println("Course Fee: Rs." + courseFee);
    }
}

class OnlineCourse extends Course {

    String platformName;
    int duration;

    OnlineCourse(int courseId, String courseName, double courseFee,
            String platformName, int duration) {

        super(courseId, courseName, courseFee);
        this.platformName = platformName;
        this.duration = duration;
    }

    @Override
    double calculateFinalFee() {
        return courseFee + (courseFee * 0.05);
    }

    @Override
    void displayDetails() {
        System.out.println("\nOnline Course Details");
        super.displayDetails();
        System.out.println("Platform Name: " + platformName);
        System.out.println("Duration: " + duration + " Months");
        System.out.println("Final Fee: Rs." + calculateFinalFee());
    }
}

class OfflineCourse extends Course {

    String classroomLocation;
    String batchTiming;

    OfflineCourse(int courseId, String courseName, double courseFee,
            String classroomLocation, String batchTiming) {

        super(courseId, courseName, courseFee);
        this.classroomLocation = classroomLocation;
        this.batchTiming = batchTiming;
    }

    @Override
    double calculateFinalFee() {
        return courseFee + (courseFee * 0.15);
    }

    @Override
    void displayDetails() {
        System.out.println("\nOffline Course Details");
        super.displayDetails();
        System.out.println("Classroom Location: " + classroomLocation);
        System.out.println("Batch Timing: " + batchTiming);
        System.out.println("Final Fee: Rs." + calculateFinalFee());
    }
}

public class OnlineCourseManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Online Course");
        System.out.println("2. Offline Course");

        System.out.print("Choose Course Type: ");
        int choice = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Course ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Course Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Course Fee: ");
        double fee = sc.nextDouble();
        sc.nextLine();

        if (id <= 0 || fee <= 0) {
            System.out.println("Invalid Course ID or Fee!");
            sc.close();
            return;
        }

        Course course = null;

        if (choice == 1) {

            System.out.print("Enter Platform Name: ");
            String platform = sc.nextLine();

            System.out.print("Enter Duration in Months: ");
            int duration = sc.nextInt();

            if (duration <= 0) {
                System.out.println("Invalid Duration!");
                sc.close();
                return;
            }

            course = new OnlineCourse(id, name, fee, platform, duration);

        } else if (choice == 2) {

            System.out.print("Enter Classroom Location: ");
            String location = sc.nextLine();

            System.out.print("Enter Batch Timing: ");
            String timing = sc.nextLine();

            course = new OfflineCourse(id, name, fee, location, timing);

        } else {
            System.out.println("Invalid Course Type!");
            sc.close();
            return;
        }

        course.displayDetails();

        sc.close();
    }
}