package staticvariable;

public class Movie {
	int id;
	String name;
	String leadCast;
	static String hall="PVR";
	static String address;


	//static block
	static {
		System.out.println("This is static block");
		hall="INOX";
		address="Pune";
		info();
	}


	public Movie(int id,String name,String leadCast)
	{
		this.id=id;
		this.name= name;
		this.leadCast = leadCast;
	}
		public void display(Movie m)
		{
			System.out.println(m.id+" "+m.name+" "+m.leadCast);
			System.out.println("Hall ="+Movie.hall);
			System.out.println("Address="+address);
		}
		
		public static void info()
		{
			System.out.println("Called From static Block");
		}

	public static void main(String[] args)
	{
		Movie m1= new Movie(101,"Krish 3","Hrithik");
		Movie m2= new Movie(102,"Animal","Ranbir");
		Movie m3= new Movie(103,"!2th Fail","Vikrant");
		Movie m4= new Movie(104,"M S Dhoni-the untold story","Sushant");
		Movie m5= new Movie(105,"Chavaa","Vicky");
		
		m1.display(m1);
		m2.display(m2);
	    m3.display(m3);
		m4.display(m4);
		m5.display(m5);
		
		System.out.println(m3.leadCast);
		System.out.println(Movie.hall);  // also say hall
	}
	}




		




