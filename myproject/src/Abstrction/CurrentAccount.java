package Abstrction;

public class CurrentAccount extends BankAccount {
	CurrentAccount(double balance) {
        super(balance);
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Current Deposit: " + amount);
    }

    public void withdraw(double amount) {
        balance -= amount;
        System.out.println("Current Withdraw: " + amount);
    }

    public double calculateInterest() {
        return balance * 0.02; // 2% interest
    }

    public static void main(String[] args) {
        BankAccount s = new SavingAccount(5000);
        s.deposit(1000);
        s.withdraw(500);
        System.out.println("Savings Interest: " + s.calculateInterest());

        BankAccount c = new CurrentAccount(8000);
        c.deposit(2000);
        c.withdraw(3000);
        System.out.println("Current Interest: " + c.calculateInterest());
    }
}
	


