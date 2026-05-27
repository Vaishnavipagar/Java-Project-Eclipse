package ExceptionHandling;

public class ThirdExample {
	public static void main(String[] args) {
		int arr[]= {11,22,33,44,55};
		try {
			System.out.println("Before");
			arr[3]= arr[3]/0;  //in try block exception will come Arithmetic exception after
			arr[7]= 77;           //exception nothing is executed
			System.out.println("After");
		}
                          //			arr[7]= 77/0;
		
		catch(Throwable e)   //when we dont know which type of exception
//		catch(RuntimeException e)
		{
		   e.printStackTrace();
		}

	}

}


