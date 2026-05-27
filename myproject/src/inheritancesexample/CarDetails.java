package inheritancesexample;

public class CarDetails extends carshowroom{
	String car1="Ferrari Spider";
	int price1=35000000;
	
	String car2="BMW i4";
	int price2=7200000;
	
	public void info()
	{
		System.out.println("Car Name:"+car1);
		System.out.println("Car price:"+price1);
	}
	public void khareedlo() {
		System.out.println("Car Name:"+car2);
		System.out.println("Car price:"+price2);
	}
	
//	public static void main(String[] args) {
	
	// single inheritance
	
//	CarDetails cd=new CarDetails();
//	//cd.display();
//	System.out.println(cd.car1+" "+cd.price1);
//	System.out.println(cd.s_name+" "+cd.address);
//	System.out.println(cd.pincode);
//	cd.display();
//		
//	}

}
