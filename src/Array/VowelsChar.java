package Array;

public class VowelsChar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
				char[] arr= {'a','b','e', 'k','i','o','u'};
				int count=0;
				for(int i=0;i<arr.length;i++) {
					if(arr[i]=='a'||arr[i]=='e'||arr[i]=='i'||arr[i]=='o'||arr[i]=='u') {
						count++;
					}
				}
				
				System.out.println("Number of Vowels="+count);


	}

}
