package arrays;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class HashSet2 {

	public static void main(String[] args) {
		Set has=new HashSet();
		Iterator it=has.iterator();
		System.out.println(has.size());
		has.add("FLM");
		has.add("Java");
		has.add(10);
		has.add(99.9);
		has.add("devops");
		has.add("servivenow");
		System.out.println(has.size());
		System.out.println(has);
		for(Object temp:has) {
			System.out.println(temp);
		}
		Object obj=null;
		while(it.hasNext()) {
			obj=it.next();
			System.out.println(obj);
		
			
		}
		
		
		

	}

}
