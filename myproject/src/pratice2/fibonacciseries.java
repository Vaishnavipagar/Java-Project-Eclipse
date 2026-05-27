package pratice2;

public class fibonacciseries {
	public static void main(String args[]) {
		int a=0,b=1 ,sum=0;
		System.out.println(a+" "+b);
		for(int i=1;i<=10;i++) {
			sum=a+b;
//			System.out.println(sum);
			a=b;
			b=sum;
			if(sum%2==0 && sum!=0) {//even no check
				System.out.println(sum+" ");
				
			}
		}
		
	
	}

}
