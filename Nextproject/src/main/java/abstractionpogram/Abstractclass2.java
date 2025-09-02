package abstractionpogram;

public class Abstractclass2 extends Abstractclass1
{
public void sum(int a,int b)
{
	int sum = a+b;
	System.out.println(sum);
}
	public static void main(String[] args) 
	{
		Abstractclass2 obj = new Abstractclass2();
		obj.display();
		System.out.println(obj.diff(10, 5));
		obj.show();
		obj.sum(4, 8);
	}

	@Override
	public void display() 
	{
		System.out.println(" This is abstract method");
	}

	@Override
	public int diff(int a, int b)
	{
		int diff = a-b;
		return diff;
	}

}
