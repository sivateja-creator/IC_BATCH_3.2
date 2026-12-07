import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PatientDAO dao = new PatientDAO();

        try {
            while (true) {
                System.out.println("\n--- Hospital Patient Management ---");
                System.out.println("1. Register Patient");
                System.out.println("2. Display All Patients");
                System.out.println("3. Search Patient");
                System.out.println("4. Update Doctor Assignment");
                System.out.println("5. Delete Patient");
                System.out.println("6. Display Doctor Details");
                System.out.println("7. Exit");
                System.out.print("Enter choice: ");

                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        System.out.print("Enter Patient ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Patient Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Age: ");
                        int age = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Disease: ");
                        String disease = sc.nextLine();

                        System.out.print("Enter Doctor Name: ");
                        String doctorName = sc.nextLine();

                        System.out.print("Enter Consultation Fee: ");
                        double fee = sc.nextDouble();

                        Patient p = new Patient(id, name, age, disease, doctorName, fee);
                        dao.registerPatient(p);
                        break;

                    case 2:
                        dao.displayAllPatients();
                        break;

                    case 3:
                        System.out.print("Enter Patient ID: ");
                        id = sc.nextInt();
                        dao.searchPatient(id);
                        break;

                    case 4:
                        System.out.print("Enter Patient ID: ");
                        id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter New Doctor Name: ");
                        doctorName = sc.nextLine();

                        dao.updateDoctor(id, doctorName);
                        break;

                    case 5:
                        System.out.print("Enter Patient ID: ");
                        id = sc.nextInt();
                        dao.deletePatient(id);
                        break;

                    case 6:
                        sc.nextLine();
                        System.out.print("Enter Doctor Name: ");
                        doctorName = sc.nextLine();

                        Doctor doctor = new Doctor(doctorName, 0, "General");
                        doctor.displayDetails();
                        break;

                    case 7:
                        System.out.println("Hospital Management System Closed!");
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