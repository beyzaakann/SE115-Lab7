import java.util.Scanner;
public class Demo {
    public static void main(String[] args) {
        BankAccount acc = new BankAccount(123456, 200);
        BankAccount acc2 = new BankAccount(67890, 570);
        Scanner input = new Scanner(System.in);
        int c;
        do {
            System.out.println("1-Deposit " + "2-Withdraw " + "3-Account Details " + "4-Exit");
            c = input.nextInt();
            switch (c) {
                case 1:
                    System.out.println("Which account 1 or 2");
                    int accChoice1 = input.nextInt();
                    System.out.println("Amount: ");
                    double a = input.nextDouble();
                    if (accChoice1 == 1) {
                        acc.deposit(a);
                    } else {
                        acc2.deposit(a);
                    }
                    break;
                case 2:
                    System.out.println("Which account 1 or 2");
                    int accChoice2 = input.nextInt();
                    System.out.println("Amount: ");
                    double b = input.nextDouble();
                    if (accChoice2 == 1) {
                        acc.withdraw(b, input);
                    } else {
                        acc2.withdraw(b, input);
                    }
                    break;
                case 3:
                    System.out.println("Which account 1 or 2");
                    int accChoice3 = input.nextInt();
                    if (accChoice3 == 1) {
                        acc.accountDetails();
                    } else {
                        acc2.accountDetails();
                    }
                    break;
                case 4:
                    System.out.println("Exiting");
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        } while (c != 4);
        acc.setAccountId(98765);
        acc.accountDetails();
        int oldID = acc.getAccountId();
        acc.setAccountId(987);
        int newID = acc.getAccountId();

        System.out.println("Old ID: " + oldID);
        System.out.println("New ID: " + newID);
    }
}