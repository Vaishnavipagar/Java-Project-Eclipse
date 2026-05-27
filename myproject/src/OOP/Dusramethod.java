package OOP;
//return--single value pass
public class Dusramethod {
	public double info(int a, int b)
	{
		return  a*b*0.5;
		
	}
	public static void main(String[] args) {
		Dusramethod dm=new Dusramethod();
		double d=dm.info(20,50);
		System.out.println(d);
		
	}

}
