// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
import java.util.Scanner;
public class GrossSalary {
   public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      System.out.println("Enter basic salary:");
      double salary=sc.nextDouble();
      System.out.println("Enter basic HRA:");
      double HRA=sc.nextDouble();
      System.out.println("Enter basic DA:");
      double DA=sc.nextDouble();
      double gross_salary=salary+HRA+DA;
      System.out.println("Gross salary:" +gross_salary);
   }
}
