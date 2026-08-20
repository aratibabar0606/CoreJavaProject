package Queue;

import java.security.KeyStore.Entry;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

public class CollectionExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		
//		ArrayDeque<String>adq=new ArrayDeque<>();
//		
//		
//		adq.offer("Apple");
//		adq.offer("Mango");
//		adq.offer("Kiwi");
//		adq.offer("Pineapple");
//		
//		
//		System.out.println(adq);
//		
//		System.out.println(adq.pollFirst());
//		
//		
//		HashSet<Integer> hs=new HashSet<>();
//		hs.add(11);
//		hs.add(22);
//		hs.add(32);
//		hs.add(55);
//		hs.add(22);
//    
//		System.out.println(hs);
//		
//		
//		LinkedHashSet<Integer> Ihs=new LinkedHashSet<>();
//		Ihs.add(111);
//		Ihs.add(222);
//		Ihs.add(322);
//		Ihs.add(555);
//		Ihs.add(222);
//    
//		System.out.println(Ihs);
//		

		
//		TreeSet<Integer>ts=new TreeSet<>();
//		ts.add(1111);
//		ts.add(2222);
//		ts.add(3222);
//		ts.add(5555);
//		ts.add(2222);
//    
//		System.out.println(ts);
//		
//		
//		for(Integer i:ts) {
//			System.out.println(i);
//		}
//		
//		Iterator i=ts.iterator();
//		
//		while(i.hasNext()) {
//			System.out.println(i.next());
//		}
//		
		
		
		
		
		HashMap<Integer,String>hm=new HashMap<Integer,String>();
		
		hm.put(101, "Mary");
		hm.put(102, "Arati");
		hm.put(103, "Samaejit");
		
		System.out.println(hm);
		
		Set<Map.Entry <Integer,String>> s=hm.entrySet();
		
		for(Entry<Integer,String> e:s) {
			System.out.printlne(e.getkey()+"-"+e.getkey());
		}
		
		
	}

}
