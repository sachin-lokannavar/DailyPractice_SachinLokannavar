public class BankAccount {
    private String name;
    private String accountNumber;
    private double balance;

    public BankAccount(String name, String accountNumber, double balance) {
        this.name = name;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name=name;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited "+amount+" New balance: "+ balance);
        System.out.println();
    }

    public void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Insufficient Balance");
            return;
        }
        balance -= amount;
        System.out.println("Withdrawn: "+amount+" New balance: " + balance);
        System.out.println();
    }

    public void displayAccountDetails() {
        System.out.println("Account Holder: " + name);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: "+ balance);
        System.out.println();
    }

    public static void main(String[] args) {
        BankAccount account = new BankAccount("Suchiro Roy", "123456789", 10000.00);
        account.displayAccountDetails();
        account.deposit(2000);
        account.withdraw(4500);
    }
}