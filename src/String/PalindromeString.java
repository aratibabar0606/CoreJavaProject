package String;

public class PalindromeString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="madam";
		//s=s.substring(0,10)+"Best "+s.substring(10);
		System.out.println(s);
		String revstr="";
		for(int i=0;i<s.length();i++) {
		
		revstr=s.charAt(i)+revstr;
		}
		if(s.equals(revstr)){
			
		
			System.out.println("It is a Palindrome");
			
			
		}else {
			System.out.println("It is Not a Palindrome");
			
		
		System.out.println(revstr);
		
		
		}
		
	}

}
