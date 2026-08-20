package Array;

public class Microsoft {
	
	String name;
	String configuration;
	String storage;
	static int count;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Microsoft l1 =new Microsoft();
		Microsoft.count=1;
		
		l1.name="Surface Laptop (8th Gen)";
		l1.configuration = "13.8-inch Touchscreen (Snapdragon X2 Plus 10-core or X2 Elite 12-core CPU)";
		l1.storage= "16GB, 24GB";
		
		System.out.println("Name of Laptop="+l1.name);
		System.out.println("Configuration of Laptop="+l1.configuration);
		System.out.println("Storage of Laptop="+l1.storage);
		
		
		Microsoft l2 =new Microsoft();
		Microsoft.count++;
		
		l2.name="Surface Laptop 7";
		l2.configuration = "13.8-inch or 15-inch Touchscreen";
		l2.storage= "16GB, 32GB";
		
		System.out.println("Name of Laptop="+l2.name);
		System.out.println("Configuration of Laptop="+l2.configuration);
		System.out.println("Storage of Laptop="+l2.storage);
		
		Microsoft l3 =new Microsoft();
		Microsoft.count++;
		
		l3.name="Surface Laptop for Business (8th Gen)";
		l3.configuration = "13.8-inch or 15-inch Touchscreen";
		l3.storage= "Up to 64GB";
		
		System.out.println("Name of Laptop="+l3.name);
		System.out.println("Configuration of Laptop="+l3.configuration);
		System.out.println("Storage of Laptop="+l3.storage);
		System.out.println(Microsoft.count);
		
		
		

	}

}
