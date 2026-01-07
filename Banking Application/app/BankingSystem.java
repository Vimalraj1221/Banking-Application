package app;

import java.util.Scanner;

public class BankingSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();

        while (true) {
            System.out.println("\n========== BANKING SYSTEM ==========");
            System.out.println("1. Create New Account");
            System.out.println("2. View Account Details");
            System.out.println("3. Deposit Amount");
            System.out.println("4. Withdraw Amount");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Account Number: ");
                    String accNo = sc.next();

                    System.out.print("Enter Customer Name: ");
                    sc.nextLine(); // consume newline
                    String name = sc.nextLine();

                    System.out.print("Enter Initial Balance: ");
                    double balance = sc.nextDouble();

                    bank.addAccount(accNo, name, balance);
                    break;

                case 2:
                    System.out.print("Enter Account Number: ");
                    bank.displayAccountInfo(sc.next());
                    break;

                case 3:
                    System.out.print("Enter Account Number: ");
                    String depAcc = sc.next();

                    System.out.print("Enter Deposit Amount: ");
                    double depAmt = sc.nextDouble();

                    bank.deposit(depAcc, depAmt);
                    break;

                case 4:
                    System.out.print("Enter Account Number: ");
                    String withAcc = sc.next();

                    System.out.print("Enter Withdrawal Amount: ");
                    double withAmt = sc.nextDouble();

                    bank.withdraw(withAcc, withAmt);
                    break;

                case 5:
                    System.out.println("🙏 Thank you for using Banking System!");
                    sc.close();
                    return;

                default:
                    System.out.println("❌ Invalid choice!");
            }
        }
    }
}
