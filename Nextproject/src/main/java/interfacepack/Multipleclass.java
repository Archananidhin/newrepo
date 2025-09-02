package interfacepack;

public class Multipleclass implements Multipleinheritanace , Multipleinheritance2
{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Multipleclass obj = new Multipleclass();
obj.show();
System.out.println(obj.mul(6, 8));
	}

	@Override
	public void show() {
		// TODO Auto-generated method stub
		System.out.println("archana");
	}

	@Override
	public int mul(int a, int b) {
		int mul = a*b;
		return mul;
	}
	

}
