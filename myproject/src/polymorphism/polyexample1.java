package polymorphism;

public class polyexample1 {
	 public void dakhava()
	 {
		 System.out.println("This is non parameterized method!");
	 }
	 public void dakhava(int date)
	 {
		System.out.println("Today is "+date+"st of August,2025"); 
		 
	 }
	 
	 public void dakhava(String teaser)
	 {
		 System.out.println("Trending teaser is "+teaser);
	 }
	 
	 public void dakhava(int a,int b,int c)
	 {
		 System.out.println("Sum = "+(a+b+c));
	 }
	 public double dakhava(double a, double b,double c) 
	 {
		 double avg=(a+b+c)/3.0;
		 return avg;
	 }
	
	public static void main(String[] args) {
		polyexample1 poly=new polyexample1();
		poly.dakhava();
		poly.dakhava(21);
		poly.dakhava("Thama");
		poly.dakhava(123,456,789);
		double avg=poly.dakhava(12.34, 34.56,56.78);
		System.out.println("Average="+avg);
		
		

	}

}
