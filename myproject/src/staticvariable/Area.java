package staticvariable;
//Write a code to create a class called as Area and Create a 3 static 
//method int it with different parameter
//circle(double radius), square(int side),
//rectangle(int length, int breadth) and 
//calculate the area of all and print it.
public class Area {
	  // Static method to calculate area of a circle
    public static void circle(double radius) {
        double pi = 3.14;  //Math.PI*radius*radius;  also write
        double area = pi * radius * radius;
        System.out.println("Area of Circle = " + area);
    }

    // Static method to calculate area of a square
    public static void square(int side)
    {
        int area = side * side;
        System.out.println("Area of Square = " + area);
    }

    // Static method to calculate area of a rectangle
    public static void rectangle(int length, int breadth)
    {
        int area = length * breadth;
        System.out.println("Area of Rectangle = " + area);
    }

    public static void main(String[] args)
    {
        // Calling static methods
        circle(7.0);
        square(5);
        rectangle(8, 4);
    }
}




