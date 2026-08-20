package Inheritance;

//Base class
class Shape {

 public double getPerimeter() {
     return 0;
 }

 public double getArea() {
     return 0;
 }
}

//Subclass
class Circle extends Shape {

 double radius;

 // Constructor
 Circle(double radius) {
     this.radius = radius;
 }

 // Override getPerimeter()
 public double getPerimeter() {
     return 2 * Math.PI * radius;
 }

 // Override getArea()
 public double getArea() {
     return Math.PI * radius * radius;
 }
}

//Main class

public class ShapeDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Circle c = new Circle(7);

	     System.out.println("Radius: " + c.radius);
	     System.out.println("Perimeter of Circle: " + c.getPerimeter());
	     System.out.println("Area of Circle: " + c.getArea());

	}

}
