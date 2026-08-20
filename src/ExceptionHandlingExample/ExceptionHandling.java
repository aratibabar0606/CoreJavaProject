package ExceptionHandlingExample;

public class ExceptionHandling {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int num1=100;
		int num2=10; // 10 OR 0
		try {
			int res=num1/num2;
			System.out.println(res);
		}
		catch(Exception e) {
			System.out.println("Exception occured:"+e);
		}
	}

}
