package polymorphism;
//Create a class BankAccount with:A final variable MIN_BALANCE
//A final method calculateInterest() A method displayAccountType()
//Create subclass SavingsAccount that:Overrides displayAccountType() using super
public class BankAccount {
	
	 final double MIN_BALANCE = 1000.0;
	 
	 public final void calculateInterest() {
	        System.out.println("Interest is calculated as per BankAccount rules.");
	    }
	 public void displayAccountType() {
	        System.out.println("This is a generic Bank Account.");
	    }
	}
	
	
	
