package inheritancesexample;

public class LivingThing {
	String name = "Generic Living Thing";
    String type = "Unknown";
    int lifespan = 0;

    public void info() {
        System.out.println("Name: " + name);
        System.out.println("Type: " + type);
        System.out.println("Lifespan (years): " + lifespan);
    }
}