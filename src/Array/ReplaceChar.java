package Array;

import java.util.Scanner;

public class ReplaceChar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		char[] arr={'A','B','C','D','E'};
		System.out.println("Enter character to Find:");
		char find=sc.next().charAt(0);
		System.out.println("Enter character to Replace:");
		char replace=sc.next().charAt(0);
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==find) {
				arr[i]=replace;
			}
		}
		
		System.out.println("Array After Replacement:");
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i]+" ");
			
		}
		
		sc.close();
		
	}

}
