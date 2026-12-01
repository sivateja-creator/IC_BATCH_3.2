import java.util.Scanner;
public class DaysConversion{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number of days:");
int d=sc.nextInt();
int y=d/365;
int rd=d%365;
int w=rd/7;
int rw=rd%7;
System.out.println("years:"+y);
System.out.println("weeks:"+w);
System.out.println("Remaining weeks:"+rw);
sc.close();
    }
}