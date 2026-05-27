package polymorphism;

public class Circle  extends shape{
	 double radius;
	 public Circle(double radius) {
	        this.radius = radius;
	    }

	    public void area() {
	        double result = Math.PI * radius * radius;
	        System.out.println("Area of Circle: " + result);
	    }
	}


