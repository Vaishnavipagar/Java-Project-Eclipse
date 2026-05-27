package String;

public class AlphaNumericCaptcha {
	 public static void main(String[] args) {
		  String str = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
				       +"abcdefghijklmnopqrstuvwxyz"
				       +"1023456789";
				       
		 for(int i=1;i<=7;i++)
		 {
			 double d = Math.random()*str.length();
			 int a= (int)d;
			 System.out.print(str.charAt(a));
		 }
	  }
	} 

	


