package Operator;

import java.util.Scanner;

public class EvenorOdd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter a Number:");
		int num=sc.nextInt();
		String result=((num%2==0)?"Even":"Odd");
		System.out.println(result);
		sc.close();

	}

}
