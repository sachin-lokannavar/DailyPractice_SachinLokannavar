/*Create a BankAccount
class with private fields for account holder'sname,
account number, and
balance.Implement methods
to deposit
and withdraw
money with
proper validation (e.g., no overdraft, positive amounts only). 
Provide getters and setters for the account holder's name and account number, 
but encapsulate the balance to be modified only through deposit and withdraw methods.
Include a method to display account details.package .vscode; */

public class bank {
    private String name;
    private double account_number;
    private double balance;

    public bank(String name, double account_number, double balance){
        this.name = name;
        this.account_number = account_number;
        this.balance = balance;
    }

    public void setName(String n){
         name = n;
    }
    public void setAccount_Number(double a){
        account_number = a;
    }

    public double getAccount_Number(){
        return account_number;
    }
    public double getName(){
        return account_number;
    }
     public void info(){
        System.out.println("NAME: " + name);
        System.out.println("Account Number: " + account_number);
        System.out.println("Balance: " + balance);
    }
      public void deposit(double amount){
        balance += amount;
        System.out.println("Deposited: " + amount + " Updated Balance: " + balance);
        System.out.println("------------------");
    }
    public void withdrawal(double amount){
        if(amount>balance){
            System.out.println("Insufficient funds:");
            return;
        }
        if(amount>0){
           balance -= amount;
           System.out.println("Withdrawal of: " + amount + " updated balance: " + balance);
           System.out.println("-------------------");  
        }else{
            System.out.println("Enter positive amount only");
        }
    }
    public static void main(String[] args) {
        bank b1 = new bank("Sachin", 33333, 3333);
        b1.info();
        b1.deposit(1555);
        b1.withdrawal(1555);
    }

}
