package ClassesAndObjects;

public class Bank {
	int balance;

    // Constructor to initialize balance
    Bank(int amount) {
        balance = amount;
    }

    // Deposit method
    void deposit(int amount) {
        balance = balance + amount;
        System.out.println("Deposited Amount: " + amount);
        System.out.println("Current Balance: " + balance);
    }

    // Withdraw method
    void withdraw(int amount) {
        if (amount <= balance) {
            balance = balance - amount;
            System.out.println("Withdrawn Amount: " + amount);
            System.out.println("Current Balance: " + balance);
        } else {
            System.out.println("Insufficient Balance!");
            System.out.println("Current Balance: " + balance);
        }
    }
    public static void main(String[] args) {
    	
        // Create Bank object with initial balance
        Bank account = new Bank(5000);

        // Deposit money
        account.deposit(2000);

        // Withdraw money
        account.withdraw(1500);
    }
}
