import java.util.*;

public class CND {
    public static void main(String args[]) {
        Scanner og = new Scanner(System.in);
        System.out.print("Enter a Number:");
        long n = og.nextLong();
         int count=0;
        for (long i=n; i>0; i=i/10) {
            count++;
        }
        System.out.println("Count:"+count);
    }
}
