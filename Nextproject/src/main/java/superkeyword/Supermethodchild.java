package superkeyword;

public class Supermethodchild extends Supermethodparent
{
public void display()
{
	super.show("hi");
	this.diff(9, 5);
	System.out.println("child class");
}
public void diff(int a, int b)
{
	super.diff(9, 6);
	int diff =a-b;
	System.out.println(diff);
}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
Supermethodchild obj=new Supermethodchild();
obj.display();
//obj.show("hi");
	}

}