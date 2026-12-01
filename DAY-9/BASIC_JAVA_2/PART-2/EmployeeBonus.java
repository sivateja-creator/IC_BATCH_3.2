import java.util.Scanner;

public class EmployeeBonus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter basic salary: ");
        double salary = sc.nextDouble();

        System.out.print("Enter years of experience: ");
        int years = sc.nextInt();

        double bonus;

        if (salary < 0 || years < 0) {
            System.out.println("Invalid Input");
        } else if (years >= 10) {
            bonus = salary * 20 / 100;
            System.out.println("Bonus = " + bonus);
        } else if (years >= 5) {
            bonus = salary * 10 / 100;
            System.out.println("Bonus = " + bonus);
        } else {
            bonus = salary * 5 / 100;
            System.out.println("Bonus = " + bonus);
        }

        sc.close();
    }
}