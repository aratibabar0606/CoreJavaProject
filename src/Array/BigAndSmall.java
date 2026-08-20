package Array;

public class BigAndSmall {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] arr= {30,20,50,80,100};
		int biggest=arr[0];
		int smallest=arr[0];
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>biggest) {
				biggest=arr[i];
			}
			if(arr[i]<smallest) {
				smallest=arr[i];
			}
		}
		System.out.println("Biggest="+biggest);
		System.out.println("Smallest="+smallest);
		

	}

}
