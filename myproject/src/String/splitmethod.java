package String;

import java.util.Scanner;

//split-->it divide the string into string array with a defined character in it 
public class splitmethod {
	public static void main(String[] args) {
//		String str="banana";
//		String arr[]=str.split("n");
//		System.out.println(arr[1]);//a
		
//		String str="how-to-split-this";
//		String arr[]=str.split("-");
//		System.out.println(arr[2]);//split
		
		
		Scanner sc = new Scanner(System.in);
        System.out.print("Enter the word: ");
        String sentence = sc.nextLine();
        String words[]=sentence.split(" ");
        for(int i=0;i<words.length;i++) {
        	String word=words[i];
        	for(int k=word.length()-1;k>=0;k--) {
        		System.out.print(word.charAt(k));
        	}
        	System.out.print(" ");
        }
		
		
	}

}
