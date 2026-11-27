
public class Depositor extends Thread {

    private BankAccount account;

    public Depositor(BankAccount account) {
        this.account = account;
    }

    public void run() {

        for (int i = 1; i <= 5; i++) {

            account.deposit(100000);

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }

        System.out.println("Depositor finished.");
    }
}
