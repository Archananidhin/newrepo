package encapsulation;

public class Child {

	public static void main(String[] args) 
	{
		Parent obj = new Parent();
		obj.setName(" Archana ");
		System.out.println(obj.getName());
		obj.setMark(80);
	System.out.println(obj.getMark());
	obj.setSubject(" English ");
	System.out.println(obj.getSubject());
	}

}
