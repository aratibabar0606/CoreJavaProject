package Array;

import java.util.Scanner;

public class ElementExistsOrNot {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		int[] arr= {30, 10, 20,50,80};
		System.out.println("Enter a Number to Search:");
		int num=sc.nextInt();
	
		boolean found=false;
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==num) {
				
				found=true;
				break;
				
			}
		}
			if(found == true) {
				System.out.println("Element is Found");
			}else {
				System.out.println("Element is Not Found");
			}
			sc.close();
			
	}

}
