import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ResultOperations dao = new ResultDAO();

        try {
            while (true) {
                System.out.println("\n--- Student Examination Management ---");
                System.out.println("1. Insert Examination Marks");
                System.out.println("2. Retrieve Results Using Student ID");
                System.out.println("3. Update Examination Marks");
                System.out.println("4. Display Students Scoring Above 80");
                System.out.println("5. Calculate Average Marks");
                System.out.println("6. Display Highest Marks");
                System.out.println("7. Exit");
                System.out.print("Enter choice: ");

                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        System.out.print("Enter Result ID: ");
                        int resultId = sc.nextInt();

                        System.out.print("Enter Student ID: ");
                        int studentId = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Student Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Subject: ");
                        String subject = sc.nextLine();

                        System.out.print("Enter Marks: ");
                        int marks = sc.nextInt();

                        if (marks < 0 || marks > 100) {
                            System.out.println("Invalid marks! Enter between 0 and 100.");
                            break;
                        }

                        StudentResult student = new StudentResult(
                            resultId, studentId, name, subject, marks
                        );

                        dao.insertResult(student);
                        break;

                    case 2:
                        System.out.print("Enter Student ID: ");
                        studentId = sc.nextInt();
                        dao.retrieveResults(studentId);
                        break;

                    case 3:
                        System.out.print("Enter Result ID: ");
                        resultId = sc.nextInt();

                        System.out.print("Enter Updated Marks: ");
                        marks = sc.nextInt();

                        if (marks < 0 || marks > 100) {
                            System.out.println("Invalid marks! Enter between 0 and 100.");
                            break;
                        }

                        dao.updateMarks(resultId, marks);
                        break;

                    case 4:
                        dao.displayAbove80();
                        break;

                    case 5:
                        dao.calculateAverageMarks();
                        break;

                    case 6:
                        dao.displayHighestMarks();
                        break;

                    case 7:
                        System.out.println("Examination Management System Closed!");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid choice!");
                }
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}