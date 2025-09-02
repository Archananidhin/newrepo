package abstractionpogram;

public class Abstractchild extends Abstractparent
{

	public static void main(String[] args) 
	{
		Abstractchild obj = new Abstractchild();
		obj.display();
		Abstractparent obj1 = new Abstractchild();  // reference creation of abstract class
	obj1.display(); 
	// obj1.call();child class property (call) wont get when calling usimg obj1 ie, reference object or through parent class object
	
	}

	@Override
	public void display() 
	{
		
		System.out.println(" Obsqura ");
	}
public void call()
{
	System.out.println("Maths");
}
public Abstractchild()
{
	System.out.println(" This is 2nd abstract class");
}
}
