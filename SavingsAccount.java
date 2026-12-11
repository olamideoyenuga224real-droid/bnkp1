public class SavingsAccount extends CheckingAccount {
    private static final long serialVersionUID = 1L;

    private double interestRate; // e.g. 0.02 means 2%

    public SavingsAccount() {
        this(0.0, 0.01);
    }

    public SavingsAccount(double balance) {
        this(balance, 0.01);
    }

    public SavingsAccount(double balance, double interestRate) {
        super(balance);
        this.interestRate = interestRate;
    }

    public static void main(String[] args) {
        SavingsAccount acct = new SavingsAccount();
        acct.start();
    }

    @Override
    protected String getAccountName() {
        return "Savings Account";
    }

    /** Adds one period of interest to the balance. Only the admin/bank calls this. */
    public void calcInterest() {
        balance += balance * interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public double getInterestRate() {
        return interestRate;
    }
}
