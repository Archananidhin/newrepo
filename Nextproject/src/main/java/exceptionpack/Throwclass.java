package exceptionpack;

public class Throwclass {

	public static void main(String[] args) throws Exception  
	{
	int age =14;
	try {
	if(age>=18)
	{
		System.out.println("Eligible for voting");
	}
	else
	{
		throw new Exception("Not Eligible");
	}
	}
	catch(Exception d)
	{
		System.out.println(" Exception is handled");
	}
	}
}
