import java.util.*;

public class SimpleInterest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter principle,rate,time:");
        double principle = sc.nextDouble();
        double rate = sc.nextDouble();
        double time = sc.nextDouble();
        double SI = (principle * rate * time) / 100;
        double Tamt = SI + principle;
        System.out.println("SI:" + SI);
        System.out.println("Total Amount:" + Tamt);
    }
}
