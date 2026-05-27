package pratice2;
import java.util.Scanner;
public class Zudio {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the amount:");

		double amount=sc.nextDouble();
		
		double bill=0.0,discount=0.0;
		if(amount>0 && amount<=1000) {
			discount=(amount*10.0)/100;
			
		}
		else if(amount>1000 && amount<=3000) {
			discount=(amount*25.0)/100;
		}
		else if(amount>3000 && amount<=5000) {
			discount=(amount*40.0)/100;
		}
		else if(amount>5000 && amount<=7000) {
			discount=(amount*50.0)/100;
		}
		else if(amount>7000 && amount<=10000) {
			discount=(amount*60.0)/100;
		}
		else {
			discount=(amount*70.0)/100;
			
		}
		System.out.println("Welcome to Zudio, you have received a discount of:" + discount);
        System.out.println("Your final discount bill is:" + (amount - discount));
		
	}

}
