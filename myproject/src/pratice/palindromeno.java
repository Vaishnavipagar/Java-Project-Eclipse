package pratice;

public class palindromeno {
	public static void main(String[] args) {
	
		for(int j=10;j<=100000;j++) {
		int num=j;
		int copy=num;
		
		int sum=0;
	
		while(num>0) {
			int  rem=num %10;
			sum=(sum*10)+rem;
			num=num/10;
		}
		if(copy==sum)
		{
			System.out.println(copy+" ");
			
		}
		}
		
	}
}

		
	

