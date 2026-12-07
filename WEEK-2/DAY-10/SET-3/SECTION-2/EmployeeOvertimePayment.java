import java.util.Scanner;

public class EmployeeOvertimePayment {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter total working hours: ");
        double hours = sc.nextDouble();

        System.out.print("Enter overtime payment per hour: ");
        double rate = sc.nextDouble();

        if (hours < 0 || rate < 0) {
            System.out.println("Invalid Input");
        } else if (hours <= 40) {
            System.out.println("No Overtime Payment");
        } else {
            double overtime = hours - 40;
            double payment = overtime * rate;

            System.out.println("Overtime Hours: " + overtime);
            System.out.println("Overtime Payment: Rs." + payment);
        }
    }
}