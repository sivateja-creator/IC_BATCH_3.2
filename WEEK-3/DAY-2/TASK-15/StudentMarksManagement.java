import java.util.*;

public class StudentMarksManagement {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        HashMap<String, Integer> students = new HashMap<>();

        int choice;

        do {
            System.out.println("\n===== STUDENT MARKS MANAGEMENT =====");
            System.out.println("1. Add Student Marks");
            System.out.println("2. Update Marks");
            System.out.println("3. Search Student Marks");
            System.out.println("4. Find Highest Marks");
            System.out.println("5. Calculate Average Marks");
            System.out.println("6. Display Passed Students");
            System.out.println("7. Display All Students");
            System.out.println("8. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    if (students.containsKey(name)) {
                        System.out.println("Student Already Exists!");
                    } else {
                        System.out.print("Enter Marks: ");
                        int marks = sc.nextInt();

                        if (marks >= 0 && marks <= 100) {
                            students.put(name, marks);
                            System.out.println("Student Marks Added Successfully!");
                        } else {
                            System.out.println("Invalid Marks! Enter 0 to 100.");
                        }
                    }
                    break;

                case 2:
                    System.out.print("Enter Student Name: ");
                    String updateName = sc.nextLine();

                    if (students.containsKey(updateName)) {
                        System.out.print("Enter New Marks: ");
                        int newMarks = sc.nextInt();

                        if (newMarks >= 0 && newMarks <= 100) {
                            students.put(updateName, newMarks);
                            System.out.println("Marks Updated Successfully!");
                        } else {
                            System.out.println("Invalid Marks!");
                        }
                    } else {
                        System.out.println("Student Not Found!");
                    }
                    break;

                case 3:
                    System.out.print("Enter Student Name to Search: ");
                    String searchName = sc.nextLine();

                    if (students.containsKey(searchName)) {
                        System.out.println("Student Name: " + searchName);
                        System.out.println("Marks: " + students.get(searchName));
                    } else {
                        System.out.println("Student Not Found!");
                    }
                    break;

                case 4:
                    if (students.isEmpty()) {
                        System.out.println("No Student Records Available!");
                    } else {
                        String topper = "";
                        int highest = -1;

                        for (String student : students.keySet()) {
                            if (students.get(student) > highest) {
                                highest = students.get(student);
                                topper = student;
                            }
                        }

                        System.out.println("Highest Scoring Student: " + topper);
                        System.out.println("Highest Marks: " + highest);
                    }
                    break;

                case 5:
                    if (students.isEmpty()) {
                        System.out.println("No Student Records Available!");
                    } else {
                        int total = 0;

                        for (int marks : students.values()) {
                            total += marks;
                        }

                        double average = (double) total / students.size();

                        System.out.println("Average Marks: " + average);
                    }
                    break;

                case 6:
                    boolean found = false;

                    System.out.println("\n===== PASSED STUDENTS =====");

                    for (String student : students.keySet()) {
                        if (students.get(student) >= 35) {
                            System.out.println(student + " - " + students.get(student));
                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("No Students Passed!");
                    }
                    break;

                case 7:
                    if (students.isEmpty()) {
                        System.out.println("No Student Records Available!");
                    } else {
                        System.out.println("\n===== ALL STUDENTS =====");

                        for (String student : students.keySet()) {
                            System.out.println(student + " - " + students.get(student));
                        }
                    }
                    break;

                case 8:
                    System.out.println("Student Marks Management Closed!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 8);

        sc.close();
    }
}