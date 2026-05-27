package inheritancesexample;

public class testbirds   extends Bird{
	String birds="parrat";
	public static void main(String[] args) {
		testbirds tb=new testbirds();
		System.out.println("bird chosen:"+tb.birds);
		tb.fly();
	}

}
