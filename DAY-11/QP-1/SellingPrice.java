//Write a program to calculate the total selling
//price after adding a given
//  profit
//  percentage to the cost price. (2 Marks)
import java.util.Scanner;
public class SellingPrice{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
System.out.println("Enter cost price:");
double costprice=sc.nextDouble();
System.out.println("Enter profit percentage:");
double profit=sc.nextDouble();
double selling_price=costprice+(costprice*profit/100);
System.out.println("Total selling price:"+selling_price);
    }
}
