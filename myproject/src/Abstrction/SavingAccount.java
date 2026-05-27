package Abstrction;

public class SavingAccount  extends BankAccount{
	SavingAccount(double balance) {
        super(balance);
	}
	public void deposit(double amount) {
        balance += amount;
        System.out.println("Savings Deposit: " + amount);
    }
	 public void withdraw(double amount) {
        balance -= amount;
        System.out.println("Savings Withdraw: " + amount);
    }
	 public double calculateInterest() {
        return balance * 0.04; // 4% interest
    }
	
}
