// Superclass representing a generic bank account
public class BankAccount {

    // Fields
    private String firstName;
    private String lastName;
    private int accountID;
    private double balance;

    // Constructor - balance starts at zero
    public BankAccount() {
        balance = 0.0;
    }

    // Add money to the account
    public void deposit(double amount) {
        balance += amount;
    }

    // Remove money from the account
    public void withdrawal(double amount) {
        balance -= amount;
    }

    // --- Setters ---
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public void setLastName(String lastName)   { this.lastName = lastName; }
    public void setAccountID(int accountID)    { this.accountID = accountID; }

    // Getters
    public String getFirstName() { return firstName; }
    public String getLastName()  { return lastName; }
    public int getAccountID()    { return accountID; }
    public double getBalance()   { return balance; }

    // Print a summary of the account
    public void accountSummary() {
        System.out.println("--- Account Summary ---");
        System.out.println("Name:       " + firstName + " " + lastName);
        System.out.println("Account ID: " + accountID);
        System.out.printf("Balance:    $%.2f%n", balance);
    }
}