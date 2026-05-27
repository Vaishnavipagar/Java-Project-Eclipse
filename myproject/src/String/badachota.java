package String;

import java.util.Scanner;

//write a code to take a string as an input and only convert
//the case of alphabetical characters
//sample Input=CybEr76@
//sample Output=cYBeR76@

public class badachota {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter a string value:");
		String str=sc.nextLine();
		String s="";
		
		for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
			if(ch>='A' && ch<='Z') {
				char a=(char)(ch+32);
				s=s+a;
			}
			else if(ch>='a' && ch<='z')
			{
				char a =(char)(ch-32);
				s=s+a;
			}
			else
			{
				s=s+ch;
			}
		
		}
		System.out.print(s);
		
	}
}