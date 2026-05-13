// Test class to demonstrate BankAccount and CheckingAccount
public class TestAccount {

    public static void main(String[] args) {

        // Test 1: Basic BankAccount
        System.out.println("===== Test 1: BankAccount =====");
        BankAccount basic = new BankAccount();
        basic.setFirstName("Jane");
        basic.setLastName("Smith");
        basic.setAccountID(1001);
        basic.deposit(500.00);
        basic.withdrawal(75.50);
        basic.accountSummary();

        System.out.println();

        // Test 2: CheckingAccount - normal withdrawal 
        System.out.println("===== Test 2: CheckingAccount (no overdraft) =====");
        CheckingAccount checking = new CheckingAccount("John", "Doe", 2001, 1.5);
        checking.deposit(1000.00);
        checking.processWithdrawal(200.00);
        checking.displayAccount();

        System.out.println();

        // Test 3: CheckingAccount - overdraft triggered 
        System.out.println("===== Test 3: CheckingAccount (overdraft) =====");
        CheckingAccount overdrawn = new CheckingAccount("Alice", "Brown", 3001, 2.0);
        overdrawn.deposit(50.00);
        overdrawn.processWithdrawal(100.00); // should trigger $30 fee
        overdrawn.displayAccount();
    }
}