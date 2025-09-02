package aggregation;

public class Class2 
{
	int rollno;
	String name;
	Class1 ref;
public Class2(String name, int rollno,Class1 ref)
{
	this.name=name;
	this.rollno=rollno;
	this.ref=ref;
}
	public void display()
	{
		System.out.println(name+rollno);
		System.out.println(ref.batchno+ ref.stream);
	}
	public static void main(String[] args)
	{
	Class1 obj1 = new Class1(2016," civil ");
Class2 obj = new Class2(" Archana ", 29,obj1);
obj.display();	
	}

}
