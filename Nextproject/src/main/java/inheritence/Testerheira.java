package inheritence;

public class Testerheira extends Employeeheira {
public void testsoft()
{
	System.out.println(name+" is testing the code");
}
public static void main(String args[])
{
	Testerheira obj = new Testerheira();
	obj.name=" archana";
	obj.work();
	obj.testsoft();
}
}