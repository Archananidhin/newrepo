package Collectionexample;

import java.util.ArrayList;
import java.util.List;

public class Class1 {

	public static void main(String[] args) 
	{
List<String> li=new ArrayList<String>();
//add: new element into collection
System.out.println(li);
li.add("blue");
li.add("green");
li.add("white");
li.add("black");
li.add("green");
System.out.println(li);	
//set-set new element on index basis
System.out.println(li.set(0,"pastel"));
System.out.println(li);	
//indexOf - to return specific index,if duplication is there then first occurrence will be shown
System.out.println(li.indexOf("green"));
//lastindexof-last Occurrence
System.out.println(li.lastIndexOf("green"));
//remove - remove an element based on index value
System.out.println(li.remove(1));
System.out.println(li);
//get- retrieve an element based on index
System.out.println(li.get(1));
//contains - to check whether an element is present in a list. if value present, then return true.if not return false
System.out.println(li.contains("green"));
	System.out.println(li.contains("red"));
	//size 
	System.out.println(li.size());
	
	for(int i = 0; i<li.size();i++)
	{
	System.out.println(li.get(i));	
	}
	// for each
	for(String l : li)
	{
		System.out.println(l);
	}
	// in case of non generic, when using for each use obj for datatype
	}

}
