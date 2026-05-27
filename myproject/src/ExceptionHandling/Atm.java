package ExceptionHandling;

public class Atm {
   int balance;
   public Atm(int balance)
   {
	   this.balance=balance;
   }
   public void withdraw(int amount) throws paiseNahiHaiException
   {
	   if(amount>balance)
	   {
		   throw new paiseNahiHaiException("BATUWA KHALI HAI!");
	   }
	   else
	   {
		   balance=balance-amount;
		   System.out.println("The remaining balance after withdraw is "+balance);
	   }
   }

}
//uncheck la garaj nhi throw keyword but checked exception la throw garaj aste