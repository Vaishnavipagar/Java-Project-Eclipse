package pratice2;
//write a code to take currency value in INR check with control value in which currency 
//among following //USD,EURO,AD,JY,WON
public class currencyconverter {
	public static void main(String[] args) {
		int INR=20000000;
		String curr="AD";
		switch(curr)
		{
		case "USD":
			System.out.println("USD="+(INR*0.012));
			break;
			
		case "EURO":
			System.out.println("EURO="+(INR*0.010));
			break;
			
		case "AD":
			System.out.println("AD="+(INR*0.018));
			break;
		
		case "JY":
			System.out.println("JY="+(INR*1.68));
			break;
			
		case "WON":
			System.out.println("WON="+(INR*15.89));
			break;
			
		default:
			System.out.println("Invalid currency code!");
		
		}
	}

}
