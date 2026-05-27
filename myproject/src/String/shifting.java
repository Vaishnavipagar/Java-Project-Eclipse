package String;
//write a code to take  string as a input and shift the characters 
//clockwise by 2 places ignore the special character and digits
//sample input=AbsgMYz@56
//sample output=CduiOAb@56

import java.util.Scanner;

public class shifting {
	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.print("Enter a string value: ");
	String str = sc.nextLine();
    String s = "";
    for(int i=0;i<str.length();i++) {
		char ch=str.charAt(i);
	
    if((ch>='A' && ch<='X')||(ch>='a' && ch<='x')) {
    	char a=(char)(ch+2);
    	s=s+a;
    }
      else if(ch=='Y'|| ch=='y'||ch=='Z'||ch=='z')
    {
    	char a=(char)(ch-24);
    	s=s+a;
    }
    else {
    	s=s+ch;
    	
    }
	}
	System.out.print("The shifted string value is ="+s);
 }
}


