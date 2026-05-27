package hasArealtionship;

public class Address {
	String area;
	String city;
	String state;
	int zipcode;
	
	public Address(String area,String city,String state,int zipcode)
	{
		this.area=area;
		this.city=city;
		this.state=state;
		this.zipcode=zipcode;
	}
	public void display()
	{
		System.out.println("Local address:"+area+", "+city+", "+","+state+", "+zipcode);
	}

}
