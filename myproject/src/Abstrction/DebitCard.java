package Abstrction;

public class DebitCard implements Payment{
	public void transaction(String txnId,int amount) {
		System.out.println("TXN ID:"+txnId);
		System.out.println("Debit card se "+amount+" rupay kat gaye!");
	}

	public static void main(String[] args) {
		DebitCard card =new DebitCard();
	
		card.transaction("txn5678", 500);

	}

}

