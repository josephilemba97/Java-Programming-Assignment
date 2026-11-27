
import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        String name = "";
        double openingBalance = 0;
        boolean validInput = true;

        try {
            System.out.print("Enter account holder's name: ");
            name = input.nextLine();

            System.out.print("Enter opening balance: MWK ");
            openingBalance = input.nextDouble();

            if (openingBalance < 0) {
                throw new IllegalArgumentException(
                    "Balance cannot be negative."
                );
            }

        } catch (InputMismatchException e) {
            System.out.println("Invalid input. Enter a number.");
            validInput = false;

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            validInput = false;

        } finally {
            System.out.println(
                "Thank you for using the bank system."
            );
            input.close();
        }

        if (!validInput) {
            return;
        }

        System.out.println("\nWelcome " + name);

        BankAccount account = new BankAccount(openingBalance);

        Depositor depositor = new Depositor(account);
        Thread withdrawer = new Thread(
            new Withdrawer(account)
        );

        depositor.setPriority(Thread.MAX_PRIORITY);
        withdrawer.setPriority(Thread.NORM_PRIORITY);

        depositor.start();
        withdrawer.start();

        try {
            depositor.join();
            withdrawer.join();

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Main thread interrupted.");
        }

        System.out.println("\nAll transactions completed.");

        System.out.println(
            "Final balance: MWK " + account.getBalance()
        );
    }
}
