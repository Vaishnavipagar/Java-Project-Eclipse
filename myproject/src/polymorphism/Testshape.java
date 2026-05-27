package polymorphism;

public class Testshape {
	public static void main(String[] args) {
        shape s1 = new Circle(5);     
        shape s2 = new Rectangle(4, 6); 

        s1.area();  
        s2.area();  
    }

}
