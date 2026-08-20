package AbstractMethodsAndClasses;

//Interface
interface Shape {
 double getArea();
}

//Rectangle class
class Rectangle implements Shape {
 double length, width;

 Rectangle(double length, double width) {
     this.length = length;
     this.width = width;
 }

 @Override
 public double getArea() {
     return length * width;
 }
}

//Circle class
class Circle implements Shape {
 double radius;

 Circle(double radius) {
     this.radius = radius;
 }

 @Override
 public double getArea() {
     return Math.PI * radius * radius;
 }
}

//Triangle class
class Triangle implements Shape {
 double base, height;

 Triangle(double base, double height) {
     this.base = base;
     this.height = height;
 }

 @Override
 public double getArea() {
     return 0.5 * base * height;
 }
}

//Main class

public class InterfaceDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Rectangle r = new Rectangle(10, 5);
	     Circle c = new Circle(7);
	     Triangle t = new Triangle(8, 6);

	     System.out.println("Rectangle Area: " + r.getArea());
	     System.out.println("Circle Area: " + c.getArea());
	     System.out.println("Triangle Area: " + t.getArea());

	}

}
