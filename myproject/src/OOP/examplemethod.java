package OOP;
//prime and palindrome example
import java.util.Scanner;
public class examplemethod {
	public void display(int a) {
		for(int j=10;j<=10000;j++) {
			int num =j;
			int count=0;
			
			for (int i=1;i<=num;i++) {
				if(num%i==0) {
					count++;
				}
			}
			int copy=num;
		    int sum=0;
			while(num>0) {
				int  rem=num %10;
				sum=(sum*10)+rem;
				num=num/10;
				}
			if(copy==sum && count==2  ) {
				System.out.println(copy);
			}
		}
		}
	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.print("Enter the limit:");
	int limit=sc.nextInt();
	examplemethod pm=new examplemethod();
	pm.display(limit);
	

	
	}

}


