class Patient {

    private int patientId;
    private String name;
    private int age;
    private String disease;
    private double consultationFee;

    Patient(int patientId, String name, int age, String disease, double consultationFee) {
        this.patientId = patientId;
        this.name = name;
        setAge(age);
        this.disease = disease;
        setConsultationFee(consultationFee);
    }

    public int getPatientId() {
        return patientId;
    }

    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age > 0 && age <= 120) {
            this.age = age;
        } else {
            System.out.println("Invalid age!");
        }
    }

    public String getDisease() {
        return disease;
    }

    public void setDisease(String disease) {
        this.disease = disease;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    public void setConsultationFee(double consultationFee) {
        if (consultationFee >= 0) {
            this.consultationFee = consultationFee;
        } else {
            System.out.println("Invalid consultation fee!");
        }
    }

    public void displayPatientInfo() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Disease: " + disease);
        System.out.println("Consultation Fee: " + consultationFee);
    }
}

public class Main {
    public static void main(String[] args) {

        Patient p1 = new Patient(101, "Siva", 21, "Fever", 500);

        p1.displayPatientInfo();

        System.out.println("-------------------");

        p1.setAge(22);
        p1.setConsultationFee(600);

        System.out.println("After Updating:");

        p1.displayPatientInfo();
    }
}