package pratice;

public class swappingNo {
	public static void main(String[] args)
	{
	int a=100,b=200;
//		int temp=0;
//		temp=a;
//		a=b;
//		b=temp;
//		System.out.println("a="+a);
//		System.out.println("b="+b);
	
	
		//without third variable
		a=a+b;
		b=a-b;
		a=a-b;
		System.out.println("a="+a);
		System.out.println("b="+b);
		
	}

}
