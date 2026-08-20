package Operator;

import java.util.Scanner;

public class SwapTwoNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a First Number:");
		int x=sc.nextInt();
		System.out.println("X="+x);
		System.out.println("Enter a Second Number:");
		int y=sc.nextInt();
		System.out.println("Y="+y);
		System.out.println("After Swap;");
		
		
		x=x+y;
		
		y=x-y;
		x=x-y;
		
		System.out.println("X="+x);
		System.out.println("Y="+y);
		sc.close();
		
		}

}
