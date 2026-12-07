import java.util.*;
public class FuelCostCalculator{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Distance in KM,Milege,Fuel Price :");
        double distance=sc.nextDouble();
        double milege=sc.nextDouble();
        double price=sc.nextDouble();
        double fuel=distance/milege;
        double cost=fuel*price;
        System.out.println("Fuel:"+fuel);
        System.out.println("Cost:"+cost);
        sc.close();
    }
}