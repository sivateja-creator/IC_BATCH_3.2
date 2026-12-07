class Employee {
    int eid;
    String ename;
    double basicSalary;
    String department;
    public Employee(int eid, String ename, double basicSalary, String department) {
        this.eid = eid;
        this.ename = ename;
        this.basicSalary = basicSalary;
        this.department = department;
    }

    void salaryReport() {

        double hra;
        double da;
        double grossSalary;
        double deduction;
        double netSalary;

        hra = basicSalary * 20 / 100;
        da = basicSalary * 10 / 100;

        grossSalary = basicSalary + hra + da;

        deduction = basicSalary * 5 / 100;

        netSalary = grossSalary - deduction;

        System.out.println("\nEmployee ID: " + eid);
        System.out.println("Employee Name: " + ename);
        System.out.println("Department: " + department);
        System.out.println("Basic Salary: " + basicSalary);
        System.out.println("HRA: " + hra);
        System.out.println("DA: " + da);
        System.out.println("Gross Salary: " + grossSalary);
        System.out.println("Deduction: " + deduction);
        System.out.println("Net Salary: " + netSalary);
    }
}

public class EmployeeSalaryCalculator {

    public static void main(String args[]) {

        Employee e1 = new Employee(101, "Siva", 30000, "AI&DS");

        Employee e2 = new Employee(102, "Phani", 40000, "CSE");

        Employee e3 = new Employee(103, "Anil", 25000, "ECE");

        e1.salaryReport();
        e2.salaryReport();
        e3.salaryReport();
    }
}