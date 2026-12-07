package model;

public class Student {
    private int studentId;
    private String studentName;
    private String department;
    private int age;

    public Student(int studentId, String studentName, String department, int age) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.department = department;
        this.age = age;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getDepartment() {
        return department;
    }

    public int getAge() {
        return age;
    }

    public void display() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Student Name: " + studentName);
        System.out.println("Department: " + department);
        System.out.println("Age: " + age);
        System.out.println("---------------------------");
    }
}