package String;

import java.util.Scanner;

// write a code to count the number of vowels,consonents,spaces and words in a given sentence
//sample input=have a great day all
//output=vowels:7
//consonents:9
//spaces:4
//words:5
public class vocco {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter a number: ");
		String str = sc.nextLine();
		String s="";
	   int v=0;
	   int c=0;
	   int sp=0;
	   int w=0;
	    for(int i=0;i<str.length();i++) {
			char ch=str.charAt(i);
	        if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
            	v++;
            	s+=ch+" ";
            }
	        else if(ch==' ') {
	        	sp++;
	        }
	        else
	        {
	        	c++;
	    }
	    }
	    
            
	    System.out.println("vowels:"+v);
	    System.out.println("consonents:"+c);
	    System.out.println("spaces:"+sp);
	    System.out.println("words:"+(sp+1));
	    } 
}



		

	


