package superassignment;

public class Divisibilityby10 extends Addition
{
public void checkdivisiblity(int a, int b)
{
	int result = super.addnum(a, b);
	System.out.println(" Sum of two numbers is "+ result);
	if(result % 10 ==0)
	{
		System.out.println(" The result is divisible by 10 ");
	}
	else
	{
		System.out.println(" The result is not divisible by 10 ");
	}
}
	public static void main(String[] args)
	{
		Divisibilityby10 obj = new Divisibilityby10()	;
	obj.checkdivisiblity(60,70);
	obj.checkdivisiblity(100, 40);
	}

}
