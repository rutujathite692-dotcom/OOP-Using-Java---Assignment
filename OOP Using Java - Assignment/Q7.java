import java.util.Scanner;

public class Q7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double balance = 10000.0;
        char choice;

        do {
            System.out.println("\n--- ATM Menu ---");
            System.out.println("a) Balance");
            System.out.println("b) Deposit Money");
            System.out.println("c) Withdraw Money");
            System.out.println("d) Exit");
            System.out.print("Enter your choice (a/b/c/d): ");
            choice = Character.toLowerCase(sc.next().charAt(0));

            switch (choice) {
                case 'a':
                    System.out.printf("Current Balance: %.2f%n", balance);
                    break;
                case 'b':
                    System.out.print("Enter amount to deposit: ");
                    double deposit = sc.nextDouble();
                    if (deposit > 0) {
                        balance += deposit;
                        System.out.printf("Deposited %.2f. New Balance: %.2f%n", deposit, balance);
                    } else {
                        System.out.println("Invalid deposit amount.");
                    }
                    break;
                case 'c':
                    System.out.print("Enter amount to withdraw: ");
                    double withdraw = sc.nextDouble();
                    if (withdraw <= 0) {
                        System.out.println("Invalid withdrawal amount.");
                    } else if (withdraw > balance) {
                        System.out.println("Insufficient balance.");
                    } else {
                        balance -= withdraw;
                        System.out.printf("Withdrawn %.2f. Remaining Balance: %.2f%n", withdraw, balance);
                    }
                    break;
                case 'd':
                    System.out.println("Thank you for using the ATM. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice! Please select a, b, c, or d.");
            }
        } while (choice != 'd');

        sc.close();
    }
}
