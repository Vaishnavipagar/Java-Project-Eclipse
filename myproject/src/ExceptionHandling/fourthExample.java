package ExceptionHandling;

public class fourthExample {
	public static void main(String[] args) {
//		multithreading not come in mock
//		collection 
		String arr[]= {"Ganpatti","Bappa","Morya!"};
		try {
			System.out.println("Happy Ganesh Chaturti");
			System.out.println(arr[3].length());
			arr[7]= "Ekdant";
			System.out.println(arr[7]);
			System.out.println("Are You ready for Visarjan");
		}
		catch (ArrayIndexOutOfBoundsException e)       //child to parent hona chahiye
		{
			e.printStackTrace();
		}
		catch(NullPointerException e)
		{
			e.printStackTrace();
		}
		catch(RuntimeException e)
		{
			e.printStackTrace();
		}
		catch(Exception e)  
		{
			e.printStackTrace();
		}
	  }
	}
		

	 



