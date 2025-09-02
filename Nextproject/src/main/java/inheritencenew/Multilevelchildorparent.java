package inheritencenew;

public class Multilevelchildorparent extends Multilevelchild {

	public void diff(int a, int b)
	{
		int diff=a-b;
		System.out.println(diff);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Multilevelchildorparent obj = new Multilevelchildorparent();
		obj.diff(9, 8);// from childorparent
	obj.sum(500, 100);  // from child
	obj.show();  // from parent
	}

}
