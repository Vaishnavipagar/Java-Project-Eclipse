package String;
//longest and smallest word in sentence
import java.util.Scanner;
public class smallestlongestword {
	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.print("Enter a sentence:");
	String sentence = sc.nextLine();
	  String words[]=sentence.split(" ");
	  int large=0;
	  int small=0;
	   for(int i=0;i<words.length;i++) {
       	String word=words[i];
       	for(int k=word.length()-1;k>=0;k--) {
    		System.out.print(word.charAt(k));
    	}
       	System.out.print(" ");
       	
	   
    
	   }
}
}
