package polymorphism;

public class TestClass {
	public static void main(String[] args) {
		Hospital doc=new Doctor();
		doc.person("Dr.Hathi", 47, "Gokul Dham");
		
		Hospital Pat=new Patient();
		Pat.person("Vaishnavi",22,"pune");
		
		Hospital visitor=new Hospital();
		visitor.person("sonal", 23, "Nashik");
		
		
		
	}

}
