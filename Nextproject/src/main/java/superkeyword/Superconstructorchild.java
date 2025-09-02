package superkeyword;

public class Superconstructorchild extends Superconstructorparent {

	public Superconstructorchild()
	{
		super(2,3);
		System.out.println(" child constructor");
	}
	public Superconstructorchild(int a, int b)
	{
		//super();
		this("Archana");
		System.out.println(a+b);
	}
	public Superconstructorchild(String s)
	{
		System.out.println(s);
	}
	public static void main(String[] args)
	{
		// TODO Auto-generated method stub
Superconstructorchild obj=new Superconstructorchild();
	Superconstructorchild obj1= new Superconstructorchild(4,4);
	}

}
