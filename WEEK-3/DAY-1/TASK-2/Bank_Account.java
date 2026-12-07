import java.util.*;
class BankAccount{
    long account_number;
    String account_holder_name;
    double balance;
    public BankAccount(long account_number, String account_holder_name, double balance) {
        this.account_number = account_number;
        this.account_holder_name = account_holder_name;
        this.balance = balance;
    }
void deposit(double amount){
    if(amount>0)
    {
        balance=balance+amount;
        
    }
    else{
        System.out.println("Invalid Deposit Amount!");
    }
}
void withdraw(double amount){
    if(amount<=0){
        System.out.println(" Invalid Amount!");
    }
    else if(amount>balance){
        System.out.println("Insufficient Balance!");
    }
    else{
        balance=balance-amount;
    }
}
void displayBalance(){
System.out.println("Account Number:"+account_number);
System.out.println("Account Holder Name:"+account_holder_name);
System.out.println("Balance:"+balance);
}
}
public class Bank_Account {
public static void main(String[] args){
    Scanner mg=new Scanner(System.in);
    BankAccount account1=new BankAccount(101,"shiva",25000);
    BankAccount account2=new BankAccount(102, "phani", 30000);
account1.displayBalance();
System.out.println("Enter Deposit Amount:");
double deposit_amt=mg.nextDouble();
account1.deposit(deposit_amt);
System.out.println("Enter withdraw Amount:");
double withdraw_amt=mg.nextDouble();
account1.withdraw(withdraw_amt);
account1.displayBalance();
System.out.println("Second Account Details:");
account2.displayBalance();
mg.close();
    }
}
