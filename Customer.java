public class Customer extends User {
    private static final long serialVersionUID = 1L;

    private CheckingAccount checking;
    private SavingsAccount savings;

    /** Default test customer: Alice, PIN 0000. */
    public Customer() {
        this("Alice", "0000");
    }

    public Customer(String userName, String PIN) {
        super(userName, PIN);
        checking = new CheckingAccount();
        savings = new SavingsAccount();
    }

    public static void main(String[] args) {
        Customer c = new Customer();
        if (c.login()) {
            c.start();
        }
    }

    public String menu() {
        return "\nCustomer Menu\n\n"
             + "0) Exit\n"
             + "1) Manage Checking Account\n"
             + "2) Manage Savings Account\n"
             + "3) change PIN\n\n"
             + "Action (0-3): ";
    }

    public void start() {
        int choice = -1;
        while (choice != 0) {
            System.out.print(menu());
            choice = Input.readInt();
            switch (choice) {
                case 0: break;
                case 1: checking.start(); break;
                case 2: savings.start(); break;
                case 3: changePin(); break;
                default: System.out.println("Please choose a number from 0 to 3.");
            }
        }
    }

    public void changePin() {
        System.out.print("Enter new PIN (digits only): ");
        String pin = Input.readLine();
        if (pin != null && pin.matches("\\d+")) {
            setPIN(pin);
            System.out.println("PIN changed.");
        } else {
            System.out.println("PIN must be all digits. PIN not changed.");
        }
    }

    public String getReport() {
        return String.format("%-12s Checking: %s   Savings: %s",
                getUserName(), checking.getBalanceString(), savings.getBalanceString());
    }
}
