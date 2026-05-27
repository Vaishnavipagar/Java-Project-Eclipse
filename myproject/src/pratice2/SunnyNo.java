package pratice2;
import java.util.Scanner;
public class SunnyNo {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number:");
		int num=sc.nextInt();
		int a=num+1;
		double d=Math.sqrt(a);
		if(d-Math.floor(d)==0)
		{
			System.out.println("Sunny No");
		}else {
			System.out.println("Not a Sunny No");
		}
	}
}
