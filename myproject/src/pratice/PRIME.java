package pratice;

public class PRIME {
	public static void main(String[] args) {
		for(int j=10;j<=100;j++) {
			int num=j;
			int count=0;
			for(int i=1;i<=num;i++) {
				if(num%i==0) {
					count++;
				}
				if(count==2) {
					System.out.println(" "+num);
				}
			}
		}
	}

}
