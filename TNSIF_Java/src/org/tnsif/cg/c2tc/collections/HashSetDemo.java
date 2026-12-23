package org.tnsif.cg.c2tc.collections;

import java.util.HashSet;
import java.util.Iterator;

public class HashSetDemo {

	public static void main(String[] args) {
		HashSet<String> set=new HashSet<>();
		
		set.add("Apple");
		set.add("Banana");
		set.add("Cherry");
		set.add(null);
		set.add(null);
		set.add("Apple");
		
		System.out.println("HashSet "+set);
		
		//iterating over the elements of the set
		System.out.println("Iterating over the set");
		Iterator<String> it=set.iterator();
		while(it.hasNext())
		{
			System.out.println(it.next());
		}


	}

}
