package polymorphism;

public class Methodoverridingparent {

	public void sum(int a, int b)
	{
		int sum = a+b;
		System.out.println(sum);
	}

	public void diff( int c, int d)
	{
		int diff = c-d;
		System.out.println(diff);
	}
	public void mul( int c, int d)
	{
		int mul = c*d;
		System.out.println(mul);
	}
}
