package Queue;

import java.util.LinkedList;
import java.util.Queue;

public class QueueExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Queue<String> s=new LinkedList<>();
		
		s.add("apple");
		s.add("orange");
		s.add("banana");
		
		
//		for(String element:s) {
//			System.out.println(element);
//			
//		}
		
		for(String i:s) {
			System.out.println(i);
		
		}

	}

}
