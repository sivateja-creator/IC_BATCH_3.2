import java.util.*;
public class EmployeeAttendanceSalary{
public static void main(String[] args){
    Scanner mg=new Scanner(System.in);
System.out.println("Enter Salary:");
double s=mg.nextDouble();
System.out.println("Enter Working Days:");
int wd=mg.nextInt();
System.out.println("Enter No of days present:");
int pd=mg.nextInt();
if(s<0 || wd<=0 || pd<=0 || pd>wd)
{
    System.out.println("Invalid Input!");
}
else{
double perday_s=s/wd;
double payable_s=perday_s*pd;
System.out.println("Perday salary:"+perday_s);
System.out.println("payable salary:"+payable_s);
}
}
}