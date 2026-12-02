import java.util.Scanner;
public class EmployeeWorkingHours {
    public static void main(String[] args){
        Scanner sc  = new Scanner(System.in);
        System.out.print("Enter the Login Hours:");
        int h1=sc.nextInt();
        System.out.print("Login minutes: " );
        int m1=sc.nextInt();
        System.out.print("Enter the Logout Hours:");
        int h2=sc.nextInt();
        System.out.print("Logout minutes: " );
        int m2=sc.nextInt();
        int login=h1*60+m1;
        int logout=h2*60+m2;
        int total=logout-login;
        System.out.println("Working Hours:"+total/60);
        System.out.println("Working minutes:"+total%60);
        sc.close();
    }

}