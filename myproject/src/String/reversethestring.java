package String;

import java.util.Scanner;

public class reversethestring {
	
		    public static void main(String[] args) {
		        Scanner sc = new Scanner(System.in);
		        System.out.print("Enter the word: ");
		        String sentence = sc.nextLine();
		        int i = 0, j = 0;
		        for (i = 0; i < sentence.length(); i = j + 1) {
		            String word = "";
		            for (j = i; j < sentence.length() && sentence.charAt(j) != ' '; j++) {
		                word = word + sentence.charAt(j);
		            }
		            for (int k = word.length() - 1; k >= 0; k--) {
		                System.out.print(word.charAt(k));
		            }
		            System.out.print(" ");
		        }
		    }
		}

     