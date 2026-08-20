package String;

public class ReverseString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="This is a java program";
		//s=s.substring(0,10)+"Best "+s.substring(10);
		System.out.println(s);
		String revstr="";
		for(int i=0;i<s.length();i++) {
			revstr=s.charAt(i)+revstr;
		}
		
		System.out.println(revstr);
		

	}

}
