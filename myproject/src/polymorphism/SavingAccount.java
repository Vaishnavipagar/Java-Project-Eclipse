package polymorphism;

public class SavingAccount  extends BankAccount{
	public void displayAccountType() {
		super.displayAccountType();
        System.out.println("This is a Savings Account.");
	}

public static void main(String[] args) {
    SavingAccount sa = new SavingAccount();

  
    System.out.println("Minimum Balance Required: " + sa.MIN_BALANCE);
 sa.calculateInterest();

 
    sa.displayAccountType();
}
}
