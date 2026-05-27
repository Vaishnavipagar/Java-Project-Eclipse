package OOP;
//write a code to pass a string word to a method called ispalindrome(String word) and the return
//type of this method should be boolean check in palindrome id the word is palindrome or not 
//and return either true or false

public class stringword {
	public boolean ispalindrome(String word) 
	{
		StringBuffer sb=new StringBuffer(word);
		sb.reverse();
		String rev=sb.toString();
		if(word.equals(rev)) {
			return true;
		}
		else {
			return false;
		}
		
	}
	
	public static void main(String[] args) {
		stringword dm=new stringword() ;
		boolean d=dm.ispalindrome("racecar");
		System.out.println(d);
		}

}
