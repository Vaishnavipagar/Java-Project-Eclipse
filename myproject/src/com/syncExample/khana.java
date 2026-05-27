package com.syncExample;

public class khana {
	static String biryani="Dum Biryani";
	static String coke="coca-cola";
	public static void tiranga() {
		synchronized(biryani)
		{
			System.out.println("BIRYANI OF TIRANGA!");
			synchronized(coke) {
				System.out.println("COKE OF TIRANGA!");
			}
		}
	}
	public static void pk_biryani()
	{
		synchronized(coke)
		{
			System.out.println("COKE OF PK_BIRYANI!");
			synchronized(biryani) {
				System.out.println("BIRYANI OF PK_BIRYANI!");
			}
	}

}
}
