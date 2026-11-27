
public class ExceptionTest {
    public static void main(String[] args) {

        BankAccount account = new BankAccount(1000000);

        try {
            account.withdraw(600000);

        } catch (InsufficientFundsException e) {
            System.out.println("Exception caught: "
                + e.getMessage());

        } catch (InterruptedException e) {
            System.out.println("Transaction interrupted.");
        }
    }
}
