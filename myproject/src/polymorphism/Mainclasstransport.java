package polymorphism;

public class Mainclasstransport {
	
		 public static void main(String[] args) {
		     Transport t1 = new Bus();
		     Transport t2 = new Train();
		     Transport t3 = new Flight();

		     t1.travel(); 
		     t2.travel(); 
		     t3.travel(); 
		 }
		}


