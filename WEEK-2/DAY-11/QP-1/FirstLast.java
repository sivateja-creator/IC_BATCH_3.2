import java.util.*;

public class FirstLast {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a digit:");
        int n = sc.nextInt();
int last_digit=n%10;
while(n>10)
{
    n=n/10;
}
int first_digit=n;
System.out.println("First digit:"+first_digit);
System.out.print("Last digit:"+last_digit);
    }
}
