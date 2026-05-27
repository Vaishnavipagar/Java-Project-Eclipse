package ExceptionHandling;

public class Dusra {
public static void main(String[] args) {
		
		//All run time exception 
		//Arithmatic and null pointer exception  
//		String str = null;
//		System.out.println("Before Exception");
//		
//		
//		 try {
//		 System.out.println(str.length());
//		 } 
//		 
//		   catch(NullPointerException e)   
//		 {
//			e.printStackTrace();                              //get only take the exception// if we rum this will getting arithmatic exception  we can handle it 
//		 }
//		 System.out.println("After exception");
		
		
		
		//number format exception 
//		String str = "abc";
//		int sum = 0;
//		System.out.println("Before Exception");
//		
//		
//		 try {
//			 sum = Integer.parseInt(str);
//		 System.out.println(str.length());
//		 } 
//		 
//		   catch(NumberFormatException e)   
//		 {
//			e.printStackTrace();                              //get only take the exception// if we rum this will getting arithmatic exception  we can handle it 
//		 }
//		 System.out.println("After exception");
		 
		 
		 
		//ArrayIndexOutOfBoundException
//		 int arr[] = {11,22,33,44,55};
//		 System.out.println("Before Exception");
//
//		 try {
//			arr[7]= 77;
//		 System.out.println(arr[77]);
//		 } 
//		 
//		   catch(ArrayIndexOutOfBoundsException e)   
//		 {
//			e.printStackTrace();                              //get only take the exception// if we rum this will getting arithmatic exception  we can handle it 
//		 }
//		 System.out.println("After exception");
		
		
		//StringIndexOutOfBoundsException 
		//Sabka paren he RunTimeException
         String str ="Cyber"; 
		 System.out.println("Before Exception");

		 try {
			char ch = str.charAt(7);
		 System.out.println(ch);
		 } 
		 
		   catch(StringIndexOutOfBoundsException e)    //StringIndex
		 {
			e.printStackTrace();                              //get only take the exception// if we rum this will getting arithmatic exception  we can handle it 
		 }
		 System.out.println("After exception");
	}
}



