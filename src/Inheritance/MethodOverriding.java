package Inheritance;


class Shape{
	
	
	//parent class
	void Draw() {
		System.out.println("Drawing a Shape");
		
	}
	
}

//child class
//class Circle extends Shape{
	void Draw(){
		//super.Draw();--for printing parent class
		System.out.println("Drawing a Circle");
	}
}

class Triangle extends Shape{
	void Draw() {
		//super.Draw();--for printing parent class
		System.out.println("Drawing a Triangle");
	}
}

public class MethodOverriding {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Shape s=new Shape();   //for parent class object creation
		s.Draw();
		
		
		Circle c=new Circle();  //for child class object creation
		c.Draw();
		
		
		
		//Dynamic Binding -parent class holds child class variable but child class cannot hold  parent variable
		//Shape v=new Circle();
		//v.Draw();
		//v=new Triangle();
		//v.Draw();

	}

}
