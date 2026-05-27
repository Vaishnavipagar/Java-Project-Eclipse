package inheritancesexample;

public class Animal extends LivingThing {
	 String species = "Generic Animal";
	    String foodType = "Unknown";  // e.g., Herbivore, Carnivore, Omnivore

	    public void animalInfo() {
	        System.out.println("Species: " + species);
	        System.out.println("Food Type: " + foodType);
	    }

	    public void move() {
	        System.out.println(species + " can move from one place to another.");
	    }
	}