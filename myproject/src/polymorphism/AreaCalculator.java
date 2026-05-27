package polymorphism;

public class AreaCalculator {
	public double area(double radius)
	{
		return Math.PI*radius*radius;
	}
	
	public double area(int side)
	{
		return side*side;
	}
	public double area(int length,int breadth)
	{
		return length *breadth;
	}
	
	public static void main(String[] args)
	{
		 AreaCalculator calc = new AreaCalculator();
		 double circleArea = calc.area(5.5);
	     double squareArea = calc.area(4);
	     double rectangleArea = calc.area(5, 8);
	     System.out.println("Area of Circle: " + circleArea);
	     System.out.println("Area of Square: " + squareArea);
	     System.out.println("Area of Rectangle: " + rectangleArea);
	}
}
