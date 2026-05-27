package Array;
import java.util.Scanner;
public class denomination {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Amount:");
		int amount=sc.nextInt();
		int deno[]= {500,200,100,50,20,10,5,2,1};
		for(int i=0;i<deno.length;i++) {
			if(amount>=deno[i]) {
			int notes=amount/deno[i];
			System.out.println(deno[i]+"x"+notes+"="+(deno[i]*notes));
			amount=amount-(deno[i]*notes);
		}
		
		}
	}

}
