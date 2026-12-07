import java.util.ArrayList;
import java.util.Scanner;

class Employee {

    private int employeeId;
    private String employeeName;
    private String department;

    Employee(int employeeId, String employeeName, String department) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.department = department;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public String getDepartment() {
        return department;
    }

    void displayEmployee() {
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Department: " + department);
    }
}

class Project {

    private int projectId;
    private String projectName;
    private int duration;
    private String status;

    private ArrayList<Employee> teamMembers;

    Project(int projectId, String projectName, int duration, String status) {
        this.projectId = projectId;
        this.projectName = projectName;
        this.duration = duration;
        this.status = status;

        teamMembers = new ArrayList<>();
    }

    public int getProjectId() {
        return projectId;
    }

    public String getProjectName() {
        return projectName;
    }

    public boolean addEmployee(Employee employee) {

        for (Employee e : teamMembers) {

            if (e.getEmployeeId() == employee.getEmployeeId()) {
                System.out.println("Employee Already Allocated!");
                return false;
            }
        }

        teamMembers.add(employee);

        System.out.println(employee.getEmployeeName() + " allocated successfully.");

        return true;
    }

    void displayProjectReport() {

        System.out.println("\nPROJECT ALLOCATION REPORT");

        System.out.println("Project ID: " + projectId);
        System.out.println("Project Name: " + projectName);
        System.out.println("Duration: " + duration + " Months");
        System.out.println("Status: " + status);

        System.out.println("\nTEAM MEMBERS:");

        if (teamMembers.isEmpty()) {
            System.out.println("No Employees Allocated.");
        } else {

            for (Employee employee : teamMembers) {

                System.out.println("--------------------");

                employee.displayEmployee();
            }
        }

        System.out.println("--------------------");
        System.out.println("Total Employees: " + teamMembers.size());
    }
}

class Team extends Project {

    private String teamName;

    Team(int projectId, String projectName, int duration,
            String status, String teamName) {

        super(projectId, projectName, duration, status);

        this.teamName = teamName;
    }

    public String getTeamName() {
        return teamName;
    }

    void displayTeamDetails() {

        System.out.println("Team Name: " + teamName);

        displayProjectReport();
    }
}

class ProjectManager extends Employee {

    private String managerRole;

    ProjectManager(int employeeId, String employeeName,
            String department, String managerRole) {

        super(employeeId, employeeName, department);

        this.managerRole = managerRole;
    }

    void displayManagerDetails() {

        System.out.println("\nPROJECT MANAGER DETAILS");

        displayEmployee();

        System.out.println("Manager Role: " + managerRole);
    }

    void allocateEmployee(Project project, Employee employee) {

        project.addEmployee(employee);
    }
}

public class EmployeeProjectAllocationSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("EMPLOYEE PROJECT ALLOCATION SYSTEM");

        System.out.print("Enter Project ID: ");
        int projectId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Project Name: ");
        String projectName = sc.nextLine();

        System.out.print("Enter Project Duration (Months): ");
        int duration = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Project Status: ");
        String status = sc.nextLine();

        System.out.print("Enter Team Name: ");
        String teamName = sc.nextLine();

        if (projectId <= 0 || projectName.trim().isEmpty()
                || duration <= 0 || status.trim().isEmpty()
                || teamName.trim().isEmpty()) {

            System.out.println("Invalid Project Details!");
            sc.close();
            return;
        }

        Team team = new Team(projectId, projectName, duration, status, teamName);

        System.out.println("\nEnter Project Manager Details");

        System.out.print("Manager ID: ");
        int managerId = sc.nextInt();
        sc.nextLine();

        System.out.print("Manager Name: ");
        String managerName = sc.nextLine();

        System.out.print("Department: ");
        String department = sc.nextLine();

        System.out.print("Manager Role: ");
        String role = sc.nextLine();

        if (managerId <= 0 || managerName.trim().isEmpty()
                || department.trim().isEmpty() || role.trim().isEmpty()) {

            System.out.println("Invalid Manager Details!");
            sc.close();
            return;
        }

        ProjectManager manager = new ProjectManager(
                managerId, managerName, department, role);

        System.out.print("\nEnter Number of Employees: ");
        int n = sc.nextInt();
        sc.nextLine();

        if (n <= 0) {
            System.out.println("Invalid Employee Count!");
            sc.close();
            return;
        }

        for (int i = 1; i <= n; i++) {

            System.out.println("\nEnter Employee " + i + " Details");

            System.out.print("Employee ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Employee Name: ");
            String name = sc.nextLine();

            System.out.print("Department: ");
            String empDepartment = sc.nextLine();

            if (id <= 0 || name.trim().isEmpty()
                    || empDepartment.trim().isEmpty()) {

                System.out.println("Invalid Employee Details!");
                continue;
            }

            Employee employee = new Employee(id, name, empDepartment);

            manager.allocateEmployee(team, employee);
        }

        manager.displayManagerDetails();

        System.out.println("\nTeam Name: " + team.getTeamName());

        team.displayProjectReport();

        sc.close();
    }
}