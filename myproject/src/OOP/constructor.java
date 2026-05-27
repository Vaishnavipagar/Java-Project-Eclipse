package OOP;

public class constructor {
	String hero;
	int sequel;
	String producer;
	
	//default constructor
	public constructor()
	{
		System.out.println("I am constructor");
		
	}
	//parameterised constructor
	public constructor(String message) {
		System.out.println(message);
	}
	public constructor(String m,int s,String p) {
		hero=m;
		sequel=s;
		producer=p;
	}
	public static void main(String[] args) {
		constructor d=new constructor();
		constructor disp=new constructor("lecture resumes on 18th");
		constructor di=new constructor("Ironman",3,"marvel");
		
		System.out.println(di.hero+" "+di.sequel+" "+di.producer);
		
		
	}

}
