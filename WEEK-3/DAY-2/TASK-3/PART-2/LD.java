import java.util.*;
public class LD {
    public static void main(String args[]) {
        Scanner og = new Scanner(System.in);
        System.out.print("Enter a Number:");
        int n = og.nextInt();
         int largest=0;
        for (int i=n; i>0; i=i/10) {
           int digit=i%10;
           if(digit>largest)
            largest=digit;
        }
        System.out.println("Largest Digit:"+largest);
    }
}
