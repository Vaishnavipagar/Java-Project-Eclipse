package polymorphism;

public class Patient  extends Hospital{
	
	String issue="Wrist Fracture";
	
	
	public void person(String name,int age,String address) {
		System.out.println("Patient Name:"+name);
		System.out.println("Patient Age:"+age);
		System.out.println("Patient Address:"+address);
		System.out.println("Patient Issue:"+issue);
	
	}

}
