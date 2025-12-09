import java.util.Scanner;

public class BankAccount {
    private int accountId;
    private double balance;
    public BankAccount(int accountId, double balance){
        this.accountId = accountId;
        this.balance = balance;
    }
    public int getAccountId(){
        return accountId;
    }
    public void setAccountId( int accountId){
        this.accountId= accountId;
    }
    public double getBalance(){
        return balance;
    }
    public void setBalance(double balance){
        this.balance = balance;
    }

    public void deposit(double amount){
        if (amount > 0) {
            balance += amount;
            System.out.println("New balance: " + balance);
        }
        else{
            System.out.println("Amount must be greater than zero");
        }
    }
    public void withdraw(double amount,  Scanner input){
        if (amount<=balance){
            balance -= amount;
            System.out.println("New balance: " + balance);
        }
        else{
            System.out.println("You do not have enough money to withdraw. Do you want to go into borrowing ?");

            String response= input.next();
            if (response.equals("yes")){
                balance -= amount;
                System.out.println("Balance: " + balance);
            }
            else{
                System.out.println("Insufficient balance");
            }
        }
    }
    public void accountDetails(){
        System.out.println("Account ID: " + accountId + "\nBalance: " + balance );
    }

}
