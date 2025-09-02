package polymorphism;

public class Methodoverridingchild extends Methodoverridingparent
{
	public void sum(int a, int b)
	{
		super.sum(4, 6);
		int sum = a+b;
		System.out.println(sum);
	}
	public void diff( int c, int d)
	{
		super.diff(5, 2);
		int diff = c-d;
		System.out.println(diff);
	}

	@Override
	public void mul(int c, int d) 
	{
		super.mul(5, 6);
	int mul = c*d;
	System.out.println(mul);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
Methodoverridingchild obj = new Methodoverridingchild();
obj.sum(5, 8);
obj.diff(2, 1);
obj.mul(2,3);
	}
}