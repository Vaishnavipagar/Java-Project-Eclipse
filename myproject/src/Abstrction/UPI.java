package Abstrction;

public class UPI implements Payment {
	public void transaction(String txnId,int amount) {
		System.out.println("TXN ID:"+txnId);
		System.out.println("Phonepay me "+amount+" rupay prapt hue!");
	}

	public static void main(String[] args) {
		UPI upi=new UPI();
		//Payment upi=new Payment();
		upi.transaction("abcd1234", 100);

	}

}
