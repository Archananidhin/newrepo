package exceptionpack;

public class Customexception
{
	public static void main(String[] args) throws ExampleException 
	{
int age=16;
if(age>=18)
{
	System.out.println("eligible");
}
else
{
	throw new ExampleException("not eligible");
}
	}

}
