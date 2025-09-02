package Collectionexample;

import java.util.HashSet;
import java.util.Set;

public class Setprogram {

	public static void main(String[] args) {
		Set<String> obj=new HashSet<String>();
		
		obj.add("hat");
		obj.add("full");
		obj.add("love");
		System.out.println(obj);

	Set<String> obj1=new HashSet<String>();
	
	obj1.add("house");
	obj1.add("flat");
	obj1.add("treehouse");
	System.out.println(obj1);

	System.out.println(obj.addAll(obj1));
	System.out.println(obj);
	
	System.out.println(obj.contains("flat"));
	System.out.println(obj.containsAll(obj1));
	
	obj.clear();
	System.out.println(obj);
	
	System.out.println(obj.isEmpty());
	
	obj1.add("flat"); // set does not allow duplication
	System.out.println(obj1);
	
	obj.remove("house");
	System.out.println(obj1);
	
	//size,containsAll,iterator
	//multiple null or same element not possible,will create duplication
	}

}
