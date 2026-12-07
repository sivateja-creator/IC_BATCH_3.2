import java.util.Scanner;

class Person {

    private int id;
    private String name;
    private int age;

    Person(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    void displayPerson() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Doctor extends Person {

    private String specialization;
    private double consultationFee;

    Doctor(int id, String name, int age, String specialization, double fee) {
        super(id, name, age);
        this.specialization = specialization;
        this.consultationFee = fee;
    }

    public String getSpecialization() {
        return specialization;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    void displayDoctor() {
        displayPerson();
        System.out.println("Specialization: " + specialization);
        System.out.println("Consultation Fee: Rs." + consultationFee);
    }
}

class Patient extends Person {

    private String disease;

    Patient(int id, String name, int age, String disease) {
        super(id, name, age);
        this.disease = disease;
    }

    public String getDisease() {
        return disease;
    }

    void displayPatient() {
        displayPerson();
        System.out.println("Disease: " + disease);
    }
}

class Appointment {

    private int appointmentId;
    private Doctor doctor;
    private Patient patient;
    private String appointmentDate;
    private String appointmentTime;
    private double consultationFee;

    Appointment(int appointmentId, Doctor doctor, Patient patient,
            String date, String time) {

        this.appointmentId = appointmentId;
        this.doctor = doctor;
        this.patient = patient;
        this.appointmentDate = date;
        this.appointmentTime = time;
        this.consultationFee = doctor.getConsultationFee();
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public String getAppointmentDate() {
        return appointmentDate;
    }

    public String getAppointmentTime() {
        return appointmentTime;
    }

    void displayAppointment() {

        System.out.println("\nAPPOINTMENT DETAILS");

        System.out.println("Appointment ID: " + appointmentId);

        System.out.println("\nDoctor Details:");
        doctor.displayDoctor();

        System.out.println("\nPatient Details:");
        patient.displayPatient();

        System.out.println("\nAppointment Date: " + appointmentDate);
        System.out.println("Appointment Time: " + appointmentTime);
        System.out.println("Consultation Fee: Rs." + consultationFee);
    }
}

class Hospital {

    private Appointment[] appointments;
    private int count;

    Hospital(int size) {
        appointments = new Appointment[size];
        count = 0;
    }

    boolean isSlotAvailable(Doctor doctor, String date, String time) {

        for (int i = 0; i < count; i++) {

            if (appointments[i].getDoctor().getId() == doctor.getId()
                    && appointments[i].getAppointmentDate().equals(date)
                    && appointments[i].getAppointmentTime().equals(time)) {

                return false;
            }
        }

        return true;
    }

    void bookAppointment(int id, Doctor doctor, Patient patient,
            String date, String time) {

        if (count >= appointments.length) {
            System.out.println("Appointment Limit Reached!");
            return;
        }

        if (!isSlotAvailable(doctor, date, time)) {
            System.out.println("Sorry! This Doctor's Slot is Already Booked.");
            return;
        }

        appointments[count] = new Appointment(id, doctor, patient, date, time);
        count++;

        System.out.println("\nAppointment Booked Successfully!");

        appointments[count - 1].displayAppointment();
    }
}

public class HospitalManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Hospital hospital = new Hospital(10);

        Doctor doctor1 = new Doctor(101, "Ramesh", 45, "Cardiologist", 800);
        Doctor doctor2 = new Doctor(102, "Suresh", 40, "Dermatologist", 600);

        System.out.println("HOSPITAL MANAGEMENT SYSTEM");

        System.out.println("\nAVAILABLE DOCTORS");

        System.out.println("1. Dr. " + doctor1.getName()
                + " - " + doctor1.getSpecialization()
                + " - Rs." + doctor1.getConsultationFee());

        System.out.println("2. Dr. " + doctor2.getName()
                + " - " + doctor2.getSpecialization()
                + " - Rs." + doctor2.getConsultationFee());

        System.out.print("\nChoose Doctor: ");
        int choice = sc.nextInt();
        sc.nextLine();

        Doctor doctor;

        if (choice == 1) {
            doctor = doctor1;
        } else if (choice == 2) {
            doctor = doctor2;
        } else {
            System.out.println("Invalid Doctor Choice!");
            sc.close();
            return;
        }

        System.out.print("Enter Patient ID: ");
        int patientId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Patient Name: ");
        String patientName = sc.nextLine();

        System.out.print("Enter Patient Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Disease: ");
        String disease = sc.nextLine();

        if (patientId <= 0 || age <= 0) {
            System.out.println("Invalid Patient Details!");
            sc.close();
            return;
        }

        Patient patient = new Patient(patientId, patientName, age, disease);

        System.out.print("Enter Appointment Date (DD-MM-YYYY): ");
        String date = sc.nextLine();

        System.out.print("Enter Appointment Time (Example: 10:00 AM): ");
        String time = sc.nextLine();

        hospital.bookAppointment(1, doctor, patient, date, time);

        sc.close();
    }
}