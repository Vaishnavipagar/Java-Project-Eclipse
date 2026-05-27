package OOP;

public class product {
	int id;
	String name;
	int price;
	String tagline;
	
//	public product(int i,String n,int p,String t)
//	{
//		id=i;
//		name=n;
//		price=p;
//		tagline=t;
//	}
	public product(int id,String name,int price,String tagline)
	{
		this.id=id;
		this.name=name;
		this.price=price;
		this.tagline=tagline;
	}
	public void display()
	{
		System.out.println(id+" "+name);
		System.out.println(price+" "+tagline);
	}
		
	public static void main(String[] args) {
		product pro1=new product(101,"parle-G",10,"G mane genius");
		System.out.println(pro1.id+" "+pro1.name);
		System.out.println(pro1.price+" "+pro1.tagline);
		
		product pro2=new product(202,"5 star",20," good");
		System.out.println(pro2.id+" "+pro2.name);
		System.out.println(pro2.price+" "+pro2.tagline);
		
		product pro3=new product(303,"centerfruit",1,"better");
		System.out.println(pro3.id+" "+pro3.name);
		System.out.println(pro3.price+" "+pro3.tagline);
		
		product pro4=new product(401,"silk",2,"good");
		pro4.display();
		
		
		
		
		}

}
