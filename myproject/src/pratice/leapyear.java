package pratice;

public class leapyear {
	public static void main(String[] args) {
		int year=2025;
		String result=(year%4==0)&&(year%100!=0)||(year%400==0)?"It is leap year":"It is not"
				+ " leap year";
		System.out.println(result);
		
	}
		

}
