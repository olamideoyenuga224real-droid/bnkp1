import java.io.Serializable;

public abstract class User implements HasMenu, Serializable {
    private static final long serialVersionUID = 1L;

    private String userName;
    private String PIN;

    public User() {
        this("", "");
    }

    public User(String userName, String PIN) {
        this.userName = userName;
        this.PIN = PIN;
    }

    /** Prompts for credentials, then checks them. */
    public boolean login() {
        System.out.print("User name: ");
        String name = Input.readLine();
        System.out.print("PIN: ");
        String pin = Input.readLine();
        boolean ok = login(name, pin);
        System.out.println(ok ? "Login Successful" : "Login failed");
        return ok;
    }

    public boolean login(String userName, String PIN) {
        return this.userName.equals(userName) && this.PIN.equals(PIN);
    }

    public void setUserName(String userName) { this.userName = userName; }
    public String getUserName() { return userName; }
    public void setPIN(String PIN) { this.PIN = PIN; }
    public String getPIN() { return PIN; }

    public abstract String getReport();
}
