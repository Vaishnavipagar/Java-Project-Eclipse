package String;
import java.util.Scanner;
// write a code to take a word as an input and convert it into its relevant PIGLATIN FORM
//sample input--trouble,happy
//sample output--oubletray,appyhay
public class convertword {
	public static void main(String[] args) {
	      Scanner sc = new Scanner(System.in);
	      System.out.print("Enter the word: ");
	      String word = sc.nextLine();
	      word=word.toLowerCase();
	      String txt="";
	      String str="";
	      
	      for(int i=0;i<word.length();i++) {
	    		char ch=word.charAt(i);
	    		 if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') 
	    		 {
	    			 txt=word.substring(i);
	    			 break;
	    		 }
	    		 else
	    		 {
	    			 str=str+ch;
	    		 }
	      }
	      System.out.println(txt+str+"ay");
	}
}

	      
	      
	      
	      
	      
	      
	      
	      
