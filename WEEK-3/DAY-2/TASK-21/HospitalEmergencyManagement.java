import java.util.*;

class Patient implements Comparable<Patient> {

    int patientId;
    String name;
    int priority;

    Patient(int patientId, String name, int priority) {
        this.patientId = patientId;
        this.name = name;
        this.priority = priority;
    }

    public int compareTo(Patient p) {
        return Integer.compare(this.priority, p.priority);
    }

    public String getPriorityName() {
        if (priority == 1) {
            return "Critical";
        } else if (priority == 2) {
            return "Serious";
        } else {
            return "Normal";
        }
    }

    public String toString() {
        return "Patient ID: " + patientId +
                "\nName: " + name +
                "\nPriority: " + getPriorityName();
    }
}

public class HospitalEmergencyManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        PriorityQueue<Patient> patients = new PriorityQueue<>();

        int choice;

        do {
            System.out.println("\n===== HOSPITAL EMERGENCY MANAGEMENT =====");
            System.out.println("1. Add New Patient");
            System.out.println("2. Process Patient");
            System.out.println("3. Display Next Patient");
            System.out.println("4. Display All Patients");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Patient ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    boolean exists = false;

                    for (Patient p : patients) {
                        if (p.patientId == id) {
                            exists = true;
                            break;
                        }
                    }

                    if (exists) {
                        System.out.println("Patient ID Already Exists!");
                        break;
                    }

                    System.out.print("Enter Patient Name: ");
                    String name = sc.nextLine().trim();

                    System.out.println("1. Critical");
                    System.out.println("2. Serious");
                    System.out.println("3. Normal");

                    System.out.print("Enter Emergency Priority: ");
                    int priority = sc.nextInt();

                    if (name.isEmpty() || priority < 1 || priority > 3) {
                        System.out.println("Invalid Patient Details!");
                    } else {
                        patients.offer(new Patient(id, name, priority));
                        System.out.println("Patient Added Successfully!");
                    }
                    break;

                case 2:
                    if (patients.isEmpty()) {
                        System.out.println("No Patients Waiting!");
                    } else {
                        Patient treated = patients.poll();
                        System.out.println("\nPatient Treated:");
                        System.out.println(treated);
                    }
                    break;

                case 3:
                    if (patients.isEmpty()) {
                        System.out.println("No Patients Waiting!");
                    } else {
                        System.out.println("\nNext Patient to be Treated:");
                        System.out.println(patients.peek());
                    }
                    break;

                case 4:
                    if (patients.isEmpty()) {
                        System.out.println("No Patients Waiting!");
                    } else {
                        System.out.println("\n===== ALL WAITING PATIENTS =====");

                        PriorityQueue<Patient> temp = new PriorityQueue<>(patients);

                        while (!temp.isEmpty()) {
                            System.out.println("--------------------");
                            System.out.println(temp.poll());
                        }
                    }
                    break;

                case 5:
                    System.out.println("Hospital Emergency System Closed!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}