package String;

import java.util.Scanner;

//write a code to count the number of vowels and consonents in a given word
//sample input=success
//output=vowels:2
//consonents:5
public class VonCo {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter a number: ");
		String str = sc.nextLine();
	   int v=0;
	   int c=0;
	    for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
	        if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
            	v++;
            }
	        else
	        {
	        	c++;
	    }
	    
            }
	    System.out.println("vowels="+v);
	    System.out.println("consonents="+c);
		
		
	}

}
