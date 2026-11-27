
import java.applet.Applet;
import java.awt.Graphics;

public class BankApplet extends Applet {

    String accountHolder;
    String bankName;

    public void init() {
        accountHolder = getParameter("accountHolder");
        bankName = getParameter("bankName");

        if (accountHolder == null) {
            accountHolder = "Not provided";
        }

        if (bankName == null) {
            bankName = "Not provided";
        }
    }

    public void start() {
        System.out.println("Bank Applet Started.");
    }

    public void paint(Graphics g) {
        g.drawString("BANK ACCOUNT DETAILS", 50, 40);
        g.drawString("Account Holder: " + accountHolder, 50, 70);
        g.drawString("Bank Name: " + bankName, 50, 100);
    }

    public void stop() {
        System.out.println("Bank Applet Stopped.");
    }

    public void destroy() {
        System.out.println("Bank Applet Destroyed.");
    }
}
