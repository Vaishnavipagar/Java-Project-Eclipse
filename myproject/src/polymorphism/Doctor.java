package polymorphism;

public class Doctor  extends Hospital{
	String spec="Ortho";
	
	
	public void person(String name,int age,String address) {
		System.out.println("Doctor name:"+name);
		System.out.println("Doctor age:"+age);
		System.out.println("Doctor Address:"+address);
		System.out.println("Doctor Specification:"+spec);
	}
	
	
//	public static void main(String[] args) {
//		Hospital doc=new Doctor();//dynamic binding
//		doc.person("Dr.Hathi", 47, "Gokuldham Society");
		
//		Hospital visitor=new Hospital();
//		visitor.person("Vaishnavi", 22, "Kalwan");
		
//	}

}
