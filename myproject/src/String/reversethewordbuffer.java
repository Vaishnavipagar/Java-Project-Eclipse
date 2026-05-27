package String;
import java.util.Scanner;
//write a code to reverse only the words from a sentence and not the order using 
//StringBuffer or StringBuilder

public class reversethewordbuffer {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a sentence:");
	String sentence=sc.nextLine();
	String words[]=sentence.split(" ");
	for(int i=0;i<words.length;i++) {
		StringBuffer sb=new StringBuffer(words[i]);
		sb.reverse();
		System.out.print(sb+" ");
	}
    
	
	
	}
}
