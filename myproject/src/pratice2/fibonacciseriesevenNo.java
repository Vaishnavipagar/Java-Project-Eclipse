package pratice2;

public class fibonacciseriesevenNo {
	public static void main(String[] args) {
		int a=0;
		int b=1;
		int sum;
		
		for(int i=2;i<=18;i++) {
			sum=a+b;
			a=b;
			b=sum;
			
			if(sum%2==0 && sum!=0) {
				System.out.println(sum+" ");
			}
		}
		
	}
 
}
