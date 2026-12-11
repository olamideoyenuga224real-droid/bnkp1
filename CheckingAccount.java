import java.io.Serializable;

public class CheckingAccount implements HasMenu, Serializable {
    private static final long serialVersionUID = 1L;

    protected double balance;

    public CheckingAccount() {
        this(0.0);
    }

    public CheckingAccount(double balance) {
        this.balance = balance;
    }

    public static void main(String[] args) {
        CheckingAccount acct = new CheckingAccount();
        acct.start();
    }

    /** Title shown when the account menu opens; subclasses override. */
    protected String getAccountName() {
        return "Checking Account";
    }

    public String menu() {
        return "\nAccount menu\n\n"
             + "0) quit\n"
             + "1) check balance\n"
             + "2) make a deposit\n"
             + "3) make a withdrawal\n\n"
             + "Please enter 0-3: ";
    }

    public void start() {
        System.out.println(getAccountName());
        int choice = -1;
        while (choice != 0) {
            System.out.print(menu());
            choice = Input.readInt();
            switch (choice) {
                case 0: break;
                case 1: checkBalance(); break;
                case 2: makeDeposit(); break;
                case 3: makeWithdrawal(); break;
                default: System.out.println("Please choose a number from 0 to 3.");
            }
        }
    }

    public double getBalance() {
        return balance;
    }

    public String getBalanceString() {
        return String.format("$%.2f", balance);
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void checkBalance() {
        System.out.println("Checking balance...");
        System.out.println("Current balance: " + getBalanceString());
    }

    /** Reads a double from the user; returns 0 on bad input. */
    private double getDouble() {
        String line = Input.readLine();
        if (line == null) return 0;
        try {
            return Double.parseDouble(line);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    public void makeDeposit() {
        System.out.println("Making a deposit...");
        System.out.print("How much to deposit? ");
        double amount = getDouble();
        if (amount <= 0) {
            System.out.println("Invalid amount. No deposit made.");
        } else {
            balance += amount;
        }
        System.out.println("New balance: " + getBalanceString());
    }

    public void makeWithdrawal() {
        System.out.println("Making a withdrawal...");
        System.out.print("How much to withdraw? ");
        double amount = getDouble();
        if (amount <= 0) {
            System.out.println("Invalid amount. No withdrawal made.");
        } else if (amount > balance) {
            System.out.println("Insufficient funds. No withdrawal made.");
        } else {
            balance -= amount;
        }
        System.out.println("New balance: " + getBalanceString());
    }
}
