package Abstrction;

public class Cash implements Payment{
	public void transaction(String txnId,int amount) {
		System.out.println("TXN ID:"+txnId);
		System.out.println("cash me  "+amount+" rupay diye gaye!");
	}
	public static void main(String[] args) {
	     Payment cash = new Cash();
	     cash.transaction("cash1234", 1000);
	}

}
