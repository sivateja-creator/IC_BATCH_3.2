import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

class Student {

    int id;
    String name;
    int marks;

    Student(int id, String name, int marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
        System.out.println("----------------");
    }
}

public class StudentRecordManagement {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Student> students = new ArrayList<>();
        HashMap<Integer, Student> map = new HashMap<>();

        while (true) {

            System.out.println("\n1. Add Student");
            System.out.println("2. Search Student");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Display Students");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();

                    if (map.containsKey(id)) {
                        System.out.println("Student ID Already Exists");
                        break;
                    }

                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Marks: ");
                    int marks = sc.nextInt();

                    Student s = new Student(id, name, marks);

                    students.add(s);
                    map.put(id, s);

                    System.out.println("Student Added Successfully");
                    break;

                case 2:
                    System.out.print("Enter Student ID: ");
                    int searchId = sc.nextInt();

                    if (map.containsKey(searchId)) {
                        map.get(searchId).display();
                    } else {
                        System.out.println("Student Not Found");
                    }
                    break;

                case 3:
                    System.out.print("Enter Student ID: ");
                    int updateId = sc.nextInt();

                    if (map.containsKey(updateId)) {

                        sc.nextLine();

                        System.out.print("Enter New Name: ");
                        String newName = sc.nextLine();

                        System.out.print("Enter New Marks: ");
                        int newMarks = sc.nextInt();

                        Student st = map.get(updateId);

                        st.name = newName;
                        st.marks = newMarks;

                        System.out.println("Student Updated Successfully");

                    } else {
                        System.out.println("Student Not Found");
                    }
                    break;

                case 4:
                    System.out.print("Enter Student ID: ");
                    int deleteId = sc.nextInt();

                    if (map.containsKey(deleteId)) {

                        Student removed = map.remove(deleteId);
                        students.remove(removed);

                        System.out.println("Student Deleted Successfully");

                    } else {
                        System.out.println("Student Not Found");
                    }
                    break;

                case 5:
                    if (students.isEmpty()) {
                        System.out.println("No Student Records");
                    } else {
                        for (Student st : students) {
                            st.display();
                        }
                    }
                    break;

                case 6:
                    System.out.println("Program Terminated");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}