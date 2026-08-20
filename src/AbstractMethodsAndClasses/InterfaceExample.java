package AbstractMethodsAndClasses;

import java.util.Scanner;

interface Payment{
	void pay();
}

class Netbanking implements Payment{

	@Override
	public void pay() {
		// TODO Auto-generated method stub
		System.out.println("Payment using Netbanking");
	}
	
}

class UPI implements Payment{

	@Override
	public void pay() {
		// TODO Auto-generated method stub
		System.out.println("Payment using UPI");
	}
	
} 
public class InterfaceExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your option: 1.Netbanking 2.UPI");
		switch(sc.nextInt()) {
		case 1:
			Payment p=new Netbanking();
			p.pay();
			break;
	    case 2:
	    	Payment p1=new UPI();
	    	p1.pay();
	    	break;
	    default:
	    	System.out.println("Invalid option");
	    	
	    	
		}

	}

}
