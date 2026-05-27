package String;
import java.util.Scanner;
public class KaprikarNo {
	public static void main(String args[]) {
		 Scanner sc = new Scanner(System.in);
		 System.out.println("Enter a number:");
		 int num = sc.nextInt();
		 int sq = num*num;
		 String square = Integer.toString(sq);
		 int div = square.length()/2;
		 int a = Integer.parseInt(square.substring(0,div));
		 int b = Integer.parseInt(square.substring(div));
		 
		 int sum = a+b;
		 if(sum==num)
		 {
			 System.out.println("Kaprikar");
		 }
		 else {
			 System.out.println("Not kaprikar");	 }
	 }
	
	}

	//write a code to generate 7 alpha numeric captcha code.
	//for ex:a7767tSn it would be different in next time 

