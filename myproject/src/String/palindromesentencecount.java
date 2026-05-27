package String;
//Write a code to take a sentence as an input and count the number of palindrome
//words in it.
//Sample Input : “Madam I’m Adam and want the racecar by noon”
//Sample Output : 3 (Madam,racecar,noon)
//(YOU CAN IGNORE THE CASE)
import java.util.Scanner;

public class palindromesentencecount {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a sentence:");
        String sentence = sc.nextLine();

        sentence = sentence.toLowerCase(); // Ignore case
        sentence = sentence.replaceAll("[^a-zA-Z ]", ""); // Remove punctuation

        String[] words = sentence.split(" ");
        int count = 0;

        for (int i = 0; i < words.length; i++) {
            String word = words[i];
            String reverse = "";

            // Reverse the word
            for (int j = word.length() - 1; j >= 0; j--) {
                reverse = reverse + word.charAt(j);
            }

         
            if (word.equals(reverse)) {
                System.out.println(word);
                count++;
            } else {
                // Not a palindrome — do nothing
            }
        }

        System.out.println("Total palindrome words: " + count);
        sc.close();
    }
}



