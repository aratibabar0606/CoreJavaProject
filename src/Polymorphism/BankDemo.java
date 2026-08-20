package Polymorphism;


class BankAccount {
    protected double balance;

    // Constructor
    public BankAccount(double balance) {
        this.balance = balance;
    }

    // Deposit method
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
        System.out.println("Current Balance: " + balance);
    }

    // Withdraw method
    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient Balance.");
        }
        System.out.println("Current Balance: " + balance);
    }
}

// Savings Account
class SavingsAccount extends BankAccount {

    public SavingsAccount(double balance) {
        super(balance);
    }

    @Override
    public void withdraw(double amount) {
        if (amount > 10000) {
            System.out.println("Withdrawal limit exceeded! Maximum limit is 10000.");
        } else if (amount <= balance) {
            balance -= amount;
            System.out.println("Savings Account: Withdrawn " + amount);
        } else {
            System.out.println("Insufficient Balance.");
        }
        System.out.println("Current Balance: " + balance);
    }
}

// Checking Account
class CheckingAccount extends BankAccount {

    public CheckingAccount(double balance) {
        super(balance);
    }

    @Override
    public void withdraw(double amount) {
        double fee = 50; // Withdrawal fee

        if (amount + fee <= balance) {
            balance = balance - amount - fee;
            System.out.println("Checking Account: Withdrawn " + amount);
            System.out.println("Transaction Fee: " + fee);
        } else {
            System.out.println("Insufficient Balance.");
        }
        System.out.println("Current Balance: " + balance);
    }
}

public class BankDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 SavingsAccount sa = new SavingsAccount(20000);
	        CheckingAccount ca = new CheckingAccount(15000);

	        System.out.println("Savings Account");
	        sa.deposit(5000);
	        sa.withdraw(12000);

	        System.out.println("\nChecking Account");
	        ca.deposit(3000);
	        ca.withdraw(5000);
	}

}
