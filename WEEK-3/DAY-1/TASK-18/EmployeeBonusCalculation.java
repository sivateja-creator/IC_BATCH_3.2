import java.util.Scanner;

class EmployeeBonus {

    double calculateBonus(double salary, int rating) {

        if (rating >= 5) {
            return salary * 0.20;
        } else if (rating >= 3) {
            return salary * 0.10;
        } else {
            return salary * 0.05;
        }
    }

    double calculateBonus(double salary, int experience) {

        if (experience >= 10) {
            return salary * 0.20;
        } else if (experience >= 5) {
            return salary * 0.10;
        } else {
            return salary * 0.05;
        }
    }

    double calculateBonus(double salary, int rating, int experience) {

        double bonus = 0;

        if (rating >= 5) {
            bonus = salary * 0.20;
        } else if (rating >= 3) {
            bonus = salary * 0.10;
        } else {
            bonus = salary * 0.05;
        }

        if (experience >= 10) {
            bonus += salary * 0.10;
        } else if (experience >= 5) {
            bonus += salary * 0.05;
        }

        return bonus;
    }
}

public class EmployeeBonusCalculation {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        EmployeeBonus employee = new EmployeeBonus();

        System.out.print("Enter Employee Salary: ");
        double salary = sc.nextDouble();

        if (salary <= 0) {
            System.out.println("Invalid Salary!");
            sc.close();
            return;
        }

        System.out.println("\n1. Bonus Based on Performance Rating");
        System.out.println("2. Bonus Based on Experience");
        System.out.println("3. Bonus Based on Rating and Experience");

        System.out.print("Choose Option: ");
        int choice = sc.nextInt();

        if (choice == 1) {

            System.out.print("Enter Performance Rating (1-5): ");
            int rating = sc.nextInt();

            if (rating < 1 || rating > 5) {
                System.out.println("Invalid Rating!");
            } else {
                double bonus = employee.calculateBonus(salary, rating);

                System.out.println("Bonus Amount: Rs." + bonus);
                System.out.println("Total Salary: Rs." + (salary + bonus));
            }

        } else if (choice == 2) {

            System.out.print("Enter Years of Experience: ");
            int experience = sc.nextInt();

            if (experience < 0) {
                System.out.println("Invalid Experience!");
            } else {
                double bonus = employee.calculateBonus(salary, experience);

                System.out.println("Bonus Amount: Rs." + bonus);
                System.out.println("Total Salary: Rs." + (salary + bonus));
            }

        } else if (choice == 3) {

            System.out.print("Enter Performance Rating (1-5): ");
            int rating = sc.nextInt();

            System.out.print("Enter Years of Experience: ");
            int experience = sc.nextInt();

            if (rating < 1 || rating > 5 || experience < 0) {
                System.out.println("Invalid Rating or Experience!");
            } else {
                double bonus = employee.calculateBonus(salary, rating, experience);

                System.out.println("Bonus Amount: Rs." + bonus);
                System.out.println("Total Salary: Rs." + (salary + bonus));
            }

        } else {
            System.out.println("Invalid Option!");
        }

        sc.close();
    }
}