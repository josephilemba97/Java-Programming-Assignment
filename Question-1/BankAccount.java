
public class BankAccount {

    private double balance;

    public BankAccount(double balance) {
        this.balance = balance;
    }

    public synchronized void deposit(double amount) {

        if (amount <= 0) {
            System.out.println("Invalid deposit amount.");
            return;
        }

        balance += amount;

        System.out.println("Deposited: MWK " + amount);
        System.out.println("New Balance: MWK " + balance);

        notifyAll();
    }

    public synchronized void withdraw(double amount)
            throws InsufficientFundsException, InterruptedException {

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
            return;
        }

        if (amount > 500000) {
            throw new InsufficientFundsException(
                "Withdrawal exceeds MWK 500,000 limit."
            );
        }

        while (balance < amount) {
            System.out.println("Insufficient balance. Waiting...");
            wait();
        }

        balance -= amount;

        System.out.println("Withdrawn: MWK " + amount);
        System.out.println("Remaining Balance: MWK " + balance);
    }

    public synchronized double getBalance() {
        return balance;
    }
}
