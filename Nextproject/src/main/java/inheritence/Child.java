package inheritence;

public class Child extends Singleparent{
public void mul()
{
	int a =8;
	int b=10;
	int mul = a*b;
	System.out.println(mul);
}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
Child obj = new Child();
obj.mul();
obj.sum(2, 2);
	}

}
