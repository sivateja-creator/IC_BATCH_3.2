// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
import java.util.Scanner;

public class CubeVolume{
   public static void main(String[] args) {
      Scanner sc= new Scanner(System.in);
      System.out.println("Enter Area:");
      int area = sc.nextInt();
      int volume =area*area*area;
      System.out.println("volume of a cube:" +volume);
   }
}
