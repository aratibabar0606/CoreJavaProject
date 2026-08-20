package ControlStatements;

import java.util.Scanner;

public class Switchcase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		double pizzprice=10.0;
		double dosaprice=15.0;
		double biryaniprice=50.0;
//		int choice=0;
//		while(choice!=99) {
		System.out.println("Enter Your choice: 1.Pizz 2.Dosa 3.Biryani");
		
		int choice=sc.nextInt();
		
		switch(choice) {
		case 1:
			System.out.println("Price of Pizz is"+pizzprice);
		    break;
	    case 2:     
		    System.out.println("Price of Dosa is"+dosaprice);
		    break;
	    case 3:
		    System.out.println("Price of Biryani is"+biryaniprice);
		    break;
		default:
			System.out.println("Choice doesn't exist!");
			
		}	
			
			
//		}
		
		
		

	}

}
