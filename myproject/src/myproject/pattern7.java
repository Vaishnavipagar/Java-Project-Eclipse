package myproject;

//word puzzle
//65-90 A-Z math .random()*26 (0-25)+65
public class pattern7 {
	public static void main(String[] args) {
		for(int i=1;i<=10;i++) {
			for(int j=1;j<10;j++) {
				double d=(Math.random()*26)+65;
				int a=(int)d;
				char ch=(char)a;
				System.out.print(ch+" ");
			}
			System.out.println();
		}
	}

}
