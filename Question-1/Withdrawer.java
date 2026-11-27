
public class Withdrawer implements Runnable {
    private BankAccount account;

    public Withdrawer(BankAccount account) {
        this.account = account;
    }

    public void run() {
        for (int i = 1; i <= 5; i++) {
            try {
                account.withdraw(100000);

                Thread.sleep(1500);

            } catch (InsufficientFundsException e) {
                System.out.println(e.getMessage());

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }

        System.out.println("Withdrawer finished.");
    }
}
