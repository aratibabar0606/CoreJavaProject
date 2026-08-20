package Operator;

import java.util.Scanner;

public class LeapYear {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a Year:");
		int year=sc.nextInt();
		System.out.println(((year % 4==0) && (year % 100 != 0)) || (year % 400==0 )? "Year is a Leap year" :"Year is  Not a Leap year");
		

	}

}
