package Collectionexample;

import java.util.ArrayList;
import java.util.Iterator;

public class Arraylistexample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
ArrayList<String> obj = new ArrayList<String>();
obj.add("book");
obj.add("pencil");
obj.add("scale");
obj.add("pen");
System.out.println(obj);
ArrayList<String> obj1 = new ArrayList<String>();
obj1.add("apple");
obj1.add("orange");
obj1.add("pappaya");
obj1.add("watermelon");
System.out.println(obj1);

// addAll - to add elements of one collection to elements of another collection
	System.out.println(obj.addAll(obj1));
	System.out.println(obj);
	System.out.println(obj1);
	
	//containsall-to check whether a list is present in another list
	System.out.println(obj.containsAll(obj1));
	System.out.println(obj1.containsAll(obj));//we added obj1 in obj.so,false
	
	//isEmpty - to check whether the list is empty or not
	System.out.println(obj.isEmpty());
	
	
	Iterator <String> it = obj.iterator();
	while(it.hasNext())
	{
		System.out.println(it.next());
	}
	it.remove();//last element removed
	System.out.println(obj);
	
	
	}

}
