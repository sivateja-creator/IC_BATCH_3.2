import java.util.*;

public class EmpovertimeCalculation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter hours:");
        int h = sc.nextInt();
        int salary = 0;
        if (h <= 40) {
            salary = h * 200;
        } else {
            int regularsalary = 40 * 200;
            int overtimehours = h - 40;
            int overtimesalary = overtimehours * 300;
            salary = regularsalary + overtimesalary;
        }
        System.out.println("weekly salary:" + salary);
    }
}
