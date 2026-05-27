package String;
//write a code to take a sentence as an input and count the frequency of word "and" and "an" in it
//sample input: "An elephant and an ant are friends"
//sample output : And-1
//                An-2
import java.util.Scanner;
public class frequencyofword {
	public static void main(String[] args) {
		    int i=0,j=0;
	        int and=0,an=0;
		    Scanner sc = new Scanner(System.in);
	        System.out.print("Enter the sentence: ");
	        String sentence = sc.nextLine();
	        int len=sentence.length();
	        for(i=0;i<len;i=j+1) {
	        	String word="";
	        	for(j=i;j<len && sentence.charAt(j)!=' ';j++) {
	        		word=word+sentence.charAt(j);
	        	}
	        	if(word.equalsIgnoreCase("and"))
	        	{
	        		and++;
	        	}
	        	if(word.equalsIgnoreCase("an")) {
	        		an++;
	        	}
	        }
	        System.out.println("Count of and= "+and);
	        System.out.println("Count of an= "+an);
	  }
}
