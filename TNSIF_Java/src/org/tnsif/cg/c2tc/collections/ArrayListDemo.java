package org.tnsif.cg.c2tc.collections;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
public class ArrayListDemo {

	public static void main(String[] args) {
		// ArrayList : student names
		
		List <String> students=new ArrayList<>();
		students.add("Ravi");
		students.add("Priya");
		students.add("Mohan");
		students.add("Tejas");
		students.add(1,"Anitha");
		System.out.println("List :"+students);
		System.out.println("Index 2 :"+students.get(2));
		students.set(2,"Pawan");
		students.remove("tejas");
		System.out.println("Updated List : "+students);
		System.out.println("Has Anitha :"+students.contains("Anitha"));
		System.out.println("Size :"+students.size());
		Collections.sort(students);
		System.out.println("Sorted list :"+students);
		
				

	}

}
