package String;
import java.util.Scanner;
//write a code to take full name as an input and abbreviate it
//sample input=Chinnaswami Muttuswami Venugopal Iyer
//sample output=C . M. V.Iyer

public class AbbreviateName {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        System.out.print("Enter full name: ");
	        String fullName = sc.nextLine();
	        String[] words = fullName.split(" ");  
	        for (int i = 0; i < words.length - 1; i++) {
	            System.out.print(words[i].charAt(0) + ". ");
	        }
	        System.out.println(words[words.length - 1]);

	     
	    }
	}


