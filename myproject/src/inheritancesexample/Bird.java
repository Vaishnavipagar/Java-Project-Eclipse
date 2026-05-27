package inheritancesexample;

public class Bird extends Animal {
	 String birdName = "Parrot";
	    double wingspan = 0.25; 

	    public void birdInfo() {
	        System.out.println("Bird Name: " + birdName);
	        System.out.println("Wingspan: " + wingspan + " meters");
	    }

	    public void fly() {
	        System.out.println(birdName + " is flying in the sky.");
	    }
	}