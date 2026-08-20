package Inheritance;


//Grandparent class
class Vehicle{
	String model;
	String brand;
	
	Vehicle(String mo,String br){
		model=mo;
		brand=br;
	}
	
}

//Parent class
class FourWheeler extends Vehicle{
	int seatingcapacity;
	boolean hasairbags;

	FourWheeler(String mo,String br,int cap,boolean airbags) {
		super(mo, br);
		seatingcapacity=cap;
		hasairbags=airbags;
		// TODO Auto-generated constructor stub
	}
}


//Child class
class Car extends FourWheeler{
	String transmissiontype;
	int bootspace;
	
	Car(String mo,String br,int cap,boolean airbags,String trtype,int botspc){
		super(mo,br,cap,airbags);
		transmissiontype=trtype;
		bootspace=botspc;
	}
}

public class Multilevel {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		Car mycar=new Car("model x","Honda",5,true,"Manual",400);
		
		System.out.println("Model="+mycar.model);
		System.out.println("Brand="+mycar.brand);
		System.out.println("Seating capacity="+mycar.seatingcapacity);
		System.out.println("Has airbags="+mycar.hasairbags);
		System.out.println("Transmission type="+mycar.transmissiontype);
		System.out.println("Bootspace="+mycar.bootspace);

	}

}
