package interfacepack;

public class Interfacechild implements Interfaceparent
{

	public static void main(String[] args) 
	{
		Interfacechild obj = new Interfacechild();
		obj.display();
		obj.show();
		obj.shows();
		Interfaceparent.sum(8, 7);
		Interfaceparent obj1 = new Interfacechild();
		obj1.display();
		obj1.show();
	}

	@Override
	public void display() {
		// TODO Auto-generated method stub
		System.out.println("hi");
	}
public void shows()
{
	System.out.println(" archana ");
}
}
