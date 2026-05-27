package Abstrction;

public  abstract class BankAccount {
	double balance;
	BankAccount(double balance){
		this.balance=balance;
	}
	public abstract void deposit(double amount);
	public abstract void withdraw(double amount);
	public abstract double calculateInterest();

}

