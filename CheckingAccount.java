// CheckingAccount extends BankAccount and adds interest rate + overdraft handling
public class CheckingAccount extends BankAccount {

    private double interestRate; // annual interest rate as a percentage

    // Constructor - passes setup to parent, then sets interest rate
    public CheckingAccount(String firstName, String lastName, int accountID, double interestRate) {
        super(); // calls BankAccount() which sets balance to 0
        setFirstName(firstName);
        setLastName(lastName);
        setAccountID(accountID);
        this.interestRate = interestRate;
    }

    // Setter/getter for interest rate
    public void setInterestRate(double rate) { this.interestRate = rate; }
    public double getInterestRate()          { return interestRate; }

    // Handles withdrawal, charges $30 fee if it causes overdraft
    public void processWithdrawal(double amount) {
        withdrawal(amount); // use parent's withdrawal method

        if (getBalance() < 0) {
            withdrawal(30); // apply $30 overdraft fee
            System.out.printf("Overdraft! $30 fee applied. New balance: $%.2f%n", getBalance());
        }
    }

    // Displays all account info including interest rate
    public void displayAccount() {
        accountSummary(); // call parent's summary
        System.out.printf("Interest Rate: %.2f%%%n", interestRate);
    }
}