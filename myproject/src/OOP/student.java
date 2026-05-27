package OOP;
//create a student class  with fileds id,name,age,address and create a print the student objects
//assigning them value from constructor and printing their details in printrecords() method
public class student {
	int id;
	String name;
	int age;
	String address;
	
	 public student(int id, String name, int age, String address) {
	        this.id = id;
	        this.name = name;
	        this.age = age;
	        this.address = address;
	    }
	 public void printRecords() {
	        System.out.println( id+" "+name);
	       System.out.println(age+" "+ address);
	       
	 }
	 public static void main(String[] args) {
	        student s1 = new student(101, "vaishnavi", 22, "Nashik");
	        student s2 = new student(102, "sonal", 20, "pune");
	        student s3=new student(103,"aishwarya",23,"mumbai");
	        student s4=new student(104,"shruti",24,"delhi");
	        student s5=new student(105,"gauri",21,"dhule");
	        
	        
	        s1.printRecords();
	        s2.printRecords();
	        s3.printRecords();
	        s4.printRecords();
	        s5.printRecords();
	

}
}
