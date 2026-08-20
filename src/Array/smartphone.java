package Array;

public class smartphone {
	
	String color;  //instance variable
	String model;
	int storage;
	static int count;  // will be initialized to 0

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        
		int x=100;  //local variable
		
		smartphone S1= new smartphone();
		smartphone.count=1;
		
		System.out.println("Color="+S1.color);
		System.out.println("Model="+S1.model);
		System.out.println("Storage="+S1.storage);
		
		S1.color="Blue";
		S1.model="Oppo";
		S1.storage=128;
		
		System.out.println("Color="+S1.color);
		System.out.println("Model="+S1.model);
		System.out.println("Storage="+S1.storage);
		
		smartphone S2= new smartphone();
		smartphone.count++;
		
		S2.color="Black";
		S2.model="Redmi";
		S2.storage=256;
		
		System.out.println("Color="+S2.color);
		System.out.println("Model="+S2.model);
		System.out.println("Storage="+S2.storage);
		
		System.out.println("Total count="+smartphone.count);
		
	}

}
