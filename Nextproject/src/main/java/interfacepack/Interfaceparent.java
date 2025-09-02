package interfacepack;

public interface Interfaceparent 
{
	int a=10;
	public static final int b=23;
public abstract void display();
default void show()
{
	//b=4;
	//a=11; in interface variable is taken as final, final field cannot change
	System.out.println("hello");
}
public static void sum(int a , int b)
{
	int sum = a+b;
	System.out.println(sum);
}
}
